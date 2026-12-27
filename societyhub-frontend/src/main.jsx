import { useEffect, useState } from 'react'
import { createRoot } from 'react-dom/client'
import './style.css'

const PAGES = {
  notices: ['Notices', ['title', 'body']],
  events: ['Events', ['title', 'event_date', 'venue']],
  dues: ['Maintenance and utilities', ['resident_id', 'type', 'amount', 'due_date', 'status']],
  complaints: ['Complaints', ['resident_id', 'title', 'details', 'status'], true],
  visitors: ['Visitors', ['resident_id', 'visitor_name', 'visit_date', 'entry_time', 'purpose', 'amount', 'pay_mode'], true],
  parking: ['Parking', ['resident_id', 'slot_no', 'vehicle_no']],
  bookings: ['Facility booking', ['resident_id', 'facility', 'booking_date', 'slot'], true],
  staff: ['Staff directory', ['name', 'job', 'phone']],
  residents: ['Residents', ['name', 'email', 'flat_no', 'phone', 'password']],
}
const ICONS = { bookings: '🏊', home: '🏠', notices: '📌', events: '🎉', dues: '💳', complaints: '🛠️', visitors: '🚪', parking: '🚗', staff: '👷', residents: '👥' }
const OPTIONS = {
  bookings: { facility: ['Clubhouse', 'Gym', 'Swimming pool', 'Party lawn'], slot: ['Morning', 'Afternoon', 'Evening'] },
  visitors: { pay_mode: ['Not paid', 'Cash', 'UPI', 'Card'] },
  dues: { type: ['Maintenance', 'Water', 'Electricity', 'Gas'], status: ['Unpaid', 'Paid'] },
  complaints: { status: ['Open', 'In progress', 'Resolved'] },
}
const label = c => c === 'resident_id' ? 'Resident' : (c[0].toUpperCase() + c.slice(1)).replace('_', ' ')

async function api(path, method = 'GET', body) {
  const res = await fetch('/api/' + path, {
    method,
    headers: method === 'GET' ? {} : { 'Content-Type': 'application/json' },
    body: body && JSON.stringify(body),
  })
  const data = await res.json().catch(() => ({}))
  if (!res.ok) throw new Error(data.error || 'Cannot reach the server')
  return data
}

function Login({ onLogin }) {
  const [error, setError] = useState('')
  const submit = e => {
    e.preventDefault()
    api('login', 'POST', Object.fromEntries(new FormData(e.target))).then(onLogin, x => setError(x.message))
  }
  return (
    <div className="auth">
    <section>
      <h1>Green Valley Residency</h1>
      <p>Your society's notices, dues, complaints and visitors in one place.</p>
    </section>
    <form className="login" onSubmit={submit}>
      <h2>Welcome back</h2>
      <label>Email<input name="email" type="email" required /></label>
      <label>Password<input name="password" type="password" required /></label>
      <button>Log in</button>
      {error && <p role="alert">{error}</p>}
    </form>
    </div>
  )
}

function Home({ user, admin, open }) {
  const [data, setData] = useState({})
  useEffect(() => {
    for (const k of ['notices', 'events', 'dues', 'complaints', 'visitors'])
      api(k).then(rows => setData(d => ({ ...d, [k]: rows })), () => {})
  }, [])
  const count = (k, test = () => true) => data[k] ? data[k].filter(test).length : '…'
  const cards = [
    ['dues', 'Unpaid dues', count('dues', r => r.status === 'Unpaid')],
    ['complaints', 'Open complaints', count('complaints', r => r.status !== 'Resolved')],
    ['visitors', 'Visitor entries', count('visitors')],
    ['events', 'Events', count('events')],
  ]
  return (
    <main>
      <header className="hero"><h2>Hello, {user.name}</h2><p>{admin ? 'Here is how the society is doing.' : 'Here is what needs your attention.'}</p></header>
      <div className="cards">{cards.map(([k, text, n]) => (
        <button key={k} className={'card ' + k} onClick={() => open(k)}><span>{ICONS[k]}</span><strong>{n}</strong>{text}</button>))}
      </div>
      {[['Maintenance dues', 'dues', ['Paid', 'Unpaid']], ['Complaints', 'complaints', ['Open', 'In progress', 'Resolved']]].map(([title, k, states]) => (
        <article key={k}><h4>{title}</h4>{states.map(st => {
          const n = (data[k] || []).filter(r => r.status === st).length
          return <p key={st}>{st}: {n}<span style={{ display: 'block', height: 10, borderRadius: 5, background: ['Paid', 'Resolved'].includes(st) ? '#2a9d74' : '#c9a45c', width: `${n / (data[k]?.length || 1) * 100}%` }} /></p>
        })}</article>))}
      <h3>Latest notices</h3>
      {(data.notices || []).slice(0, 3).map(n => <article key={n.id}><h4>{n.title}</h4><p>{n.body}</p></article>)}
      {data.notices?.length === 0 && <p>No notices yet.</p>}
    </main>
  )
}

function Page({ id, admin, onExpired }) {
  const [title, allCols, residentCreates] = PAGES[id]
  const [rows, setRows] = useState(null)
  const [people, setPeople] = useState([])
  const [error, setError] = useState('')
  const [search, setSearch] = useState('')
  const [edit, setEdit] = useState(null)
  const [receipt, setReceipt] = useState(null)
  const cols = allCols.filter(c => admin || c !== 'resident_id')
  const fields = cols.filter(c => admin || !['status', 'amount', 'pay_mode'].includes(c))
  const options = OPTIONS[id] || {}
  const fail = e => e.message === 'Log in to continue' ? onExpired() : setError(e.message)
  const load = () => api(id).then(setRows, fail)

  useEffect(() => {
    load()
    if (admin && allCols.includes('resident_id')) api('residents').then(setPeople, fail)
  }, [])

  const run = (path, method, body) => {
    setError('')
    return api(path, method, body).then(() => { load(); return true }, fail)
  }
  const add = e => {
    e.preventDefault()
    const form = e.target
    run(edit ? `${id}/${edit.id}` : id, edit ? 'PUT' : 'POST', Object.fromEntries(new FormData(form))).then(ok => { if (ok) { form.reset(); setEdit(null) } })
  }
  const input = c => {
    if (c === 'resident_id') return (
      <select name={c} required={id !== 'visitors'} defaultValue={edit?.[c]}>
        <option value="">Choose</option>
        {people.map(p => <option key={p.id} value={p.id}>{p.flat_no} {p.name}</option>)}
      </select>)
    if (options[c]) return <select name={c} defaultValue={edit?.[c]}>{options[c].map(o => <option key={o}>{o}</option>)}</select>
    const now = new Date(Date.now() - new Date().getTimezoneOffset() * 60000).toISOString()
    const start = id !== 'visitors' ? '' : c === 'visit_date' ? now.slice(0, 10) : c === 'entry_time' ? now.slice(11, 16) : ''
    const type = c === 'entry_time' ? 'time' : c.endsWith('date') ? 'date' : c === 'amount' ? 'number' : c === 'email' || c === 'password' ? c : 'text'
    return <input name={c} defaultValue={edit?.[c] ?? start} type={type} step="0.01" min="0" required={!(id === 'visitors' && c === 'amount') && !['details', 'venue', 'phone', 'purpose', 'vehicle_no', 'flat_no'].includes(c)} />
  }
  const show = (row, c) => {
    if (c === 'resident_id') {
      const p = people.find(x => x.id === row[c])
      return p ? `${p.flat_no || ''} ${p.name}` : row[c]
    }
    if (c === 'status' && admin) return (
      <select aria-label="Status" value={row[c]} onChange={e => run(`${id}/${row.id}`, 'PUT', { status: e.target.value })}>
        {options[c].map(o => <option key={o}>{o}</option>)}
      </select>)
    if (c === 'status') return <span className={'badge ' + row[c].replace(' ', '')}>{row[c]}</span>
    return row[c]
  }
  const shown = cols.filter(c => c !== 'password')

  return (
    <main>
      <h2>{ICONS[id]} {title}</h2>
      {(admin || residentCreates) && (
        <form className="add" onSubmit={add} key={edit?.id || 'new'}>
          {fields.filter(c => !(edit && c === 'password')).map(c => <label key={c}>{label(c)}{input(c)}</label>)}
          <button>{edit ? 'Save changes' : 'Add'}</button>
          {edit && <button type="button" className="quiet" onClick={() => setEdit(null)}>Cancel</button>}
        </form>)}
      {admin && id === 'dues' && (
        <form className="add" onSubmit={async e => {
          e.preventDefault()
          const f = Object.fromEntries(new FormData(e.target))
          const todo = people.filter(p => !rows.some(r => r.resident_id === p.id && r.type === 'Maintenance' && r.due_date === f.due_date))
          if (!confirm(`Create maintenance bills for ${todo.length} residents?`)) return
          for (const p of todo) await run('dues', 'POST', { ...f, resident_id: p.id, type: 'Maintenance', status: 'Unpaid' })
        }}>
          <label>Monthly amount<input name="amount" type="number" min="1" required /></label>
          <label>Due date<input name="due_date" type="date" required /></label>
          <button>Bill all residents</button>
        </form>)}
      {error && <p role="alert">{error}</p>}
      <input className="search" type="search" placeholder="Search" aria-label="Search" value={search} onChange={e => setSearch(e.target.value)} />
      {!rows ? <p>Loading</p> : !rows.length ? <p>No records yet.</p> : (
        <div className="scroll"><table>
          <thead><tr>{shown.map(c => <th key={c}>{label(c)}</th>)}{(admin || id === 'dues') && <th />}</tr></thead>
          <tbody>{rows.filter(r => shown.map(c => c === 'status' ? r[c] : show(r, c)).join(' ').toLowerCase().includes(search.toLowerCase())).map(r => (
            <tr key={r.id}>
              {shown.map(c => <td key={c}>{show(r, c)}</td>)}
              {!admin && id === 'dues' && <td>{r.status === 'Paid' && <button onClick={() => setReceipt(r)}>Receipt</button>}</td>}
              {admin && <td>{id === 'dues' && r.status === 'Paid' && <button onClick={() => setReceipt(r)}>Receipt</button>}{id === 'visitors' && r.pay_mode && r.pay_mode !== 'Not paid' && Number(r.amount) > 0 && <button onClick={() => setReceipt(r)}>Receipt</button>} <button onClick={() => setEdit(r)}>Edit</button> <button className="quiet" onClick={() => confirm('Delete this record?') && run(`${id}/${r.id}`, 'DELETE')}>Delete</button></td>}
            </tr>))}
          </tbody>
        </table></div>)}
      {receipt && (
        <div className="overlay">
          <div className="receipt">
            <h3>Green Valley Residency payment receipt</h3>
            <p>Receipt no. {id === 'dues' ? 'M' : 'V'}-{receipt.id}</p>
            {admin && id === 'dues' && <p><b>Resident:</b> {show(receipt, 'resident_id')}</p>}
            {(id === 'dues' ? ['type', 'amount', 'due_date'] : ['visitor_name', 'visit_date', 'entry_time', 'purpose', 'amount', 'pay_mode']).map(c => (
              <p key={c}><b>{label(c)}:</b> {c === 'amount' ? '₹' : ''}{receipt[c]}</p>))}
            <button onClick={() => window.print()}>Print</button> <button className="quiet" onClick={() => setReceipt(null)}>Close</button>
          </div>
        </div>)}
    </main>
  )
}

function Landing({ onStart }) {
  const features = [['💳','Maintenance','Track dues for upkeep, water, power and gas.'],['🛠️','Complaints','Raise an issue and follow it until resolved.'],
    ['📌','Notices and events','Keep every resident informed.'],['🚪','Visitors','Log entries and print payment receipts.'],
    ['🚗','Parking','Know who holds each slot.'],['👷','Staff directory','Reach the right person quickly.']]
  return (
    <div className="landing">
      <header><b>Green Valley Residency</b><a href="#features">Features</a><a href="#tech">Architecture</a><button onClick={onStart}>Log in</button></header>
      <section className="banner">
        <small>SocietyHub · Residential society management</small>
        <h1>Living well, managed beautifully</h1>
        <p>One place for residents and administrators to handle daily society life.</p>
        <button onClick={onStart}>Enter resident portal</button>
      </section>
      <section id="features"><h2>What you can do</h2>
        <div className="grid">{features.map(([i, t, d]) => <div className="tile" key={t}><span>{i}</span><h3>{t}</h3><p>{d}</p></div>)}</div>
      </section>
      <section id="tech"><h2>How it is built</h2>
        <div className="grid">{['Auth','Billing','Community','Security'].map(n => <div className="tile" key={n}><h3>{n} service</h3><p>Spring Boot and Hibernate with its own MySQL database.</p></div>)}</div>
        <p className="stack">React · Vite · Java · Spring Boot · Hibernate · Maven · MySQL · GitHub Actions</p>
      </section>
      <footer>Green Valley Residency · CDAC project</footer>
    </div>
  )
}

function Password() {
  const [msg, setMsg] = useState('')
  return (
    <main><h2>Change password</h2>
      <form className="add" onSubmit={e => {
        e.preventDefault()
        const form = e.target
        api('password', 'POST', Object.fromEntries(new FormData(form))).then(() => { form.reset(); setMsg('Password changed.') }, x => setMsg(x.message))
      }}>
        <label>Current password<input name="current" type="password" required /></label>
        <label>New password<input name="next" type="password" minLength="8" required /></label>
        <button>Change</button>
      </form>
      <p role="status">{msg}</p>
    </main>
  )
}

function App() {
  const [start, setStart] = useState(false)
  const [user, setUser] = useState(null)
  const [page, setPage] = useState('home')
  if (!user && !start) return <Landing onStart={() => setStart(true)} />
  if (!user) return <Login onLogin={u => { setPage('home'); setUser(u) }} />
  const admin = user.role === 'ADMIN'
  return (
    <div className="shell">
      <nav>
        <h1>Green Valley Residency</h1>
        {['home', ...Object.keys(PAGES)].filter(k => admin || k !== 'residents').map(k => (
          <button key={k} aria-current={k === page ? 'page' : undefined} onClick={() => setPage(k)}><span>{ICONS[k]}</span>{PAGES[k]?.[0] || 'Dashboard'}</button>))}
        {!admin && <button onClick={() => setPage('password')}>🔑 Change password</button>}
        <button onClick={() => api('logout', 'POST').finally(() => setUser(null))}>Log out {user.name}</button>
      </nav>
      {page === 'password' ? <Password /> : page === 'home'
        ? <Home user={user} admin={admin} open={setPage} />
        : <Page key={page} id={page} admin={admin} onExpired={() => setUser(null)} />}
    </div>
  )
}

createRoot(document.getElementById('root')).render(<App />)
