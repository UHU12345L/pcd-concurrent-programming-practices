# Concurrent and Distributed Programming - Practices

**Course:** Concurrent and Distributed Programming (Programación Concurrente y Distribuida)\
**University:** Universidad de Huelva\
**Year:** 2026-2027

## 📄 Description

Practices of the PCD course, written in Java. Each practice builds on the previous one:
a circular queue implemented in Practice 1 is progressively extended until it becomes a
shared object used by concurrent threads.

## 📁 Repository Structure

| Folder | Practice | Topic |
|--------|----------|-------|
| `Practica1_PCD` | Practice 1 | Circular queue with array |
| `Practica2_PCD` | Practice 2 | Thread creation: producer and consumers |
| `Practica3_PCD` | Practice 3 | Synchronized queue with graphical view (Frame and Canvas) |
| `Practica4_PCD` | Practice 4 | Synchronization conditions with wait and notifyAll |
| `Practica5_PCD` | Practice 5 | Synchronization condition: restaurant payment points with priorities |
| `Practica6_PCD` | Practice 6 | Semaphores: escalators with limits per section and in total |
| `Practica7_PCD` | Practice 7 | Thread pools: sled slopes with priorities and returned values |
| `Practica8_PCD` | Practice 8 | Locks and conditions: ski equipment rental in chained zones |
| `Practica9_PCD` | Practice 9 | Java RMI: turnstiles with adjacent pairs and a remote client |

Each folder contains the NetBeans project and the assignment statement (PDF).

---

## 🔁 Practice 1 - Circular Queue with Array

### Description

First contact with Java and NetBeans. Implementation of a **circular queue** backed by a
fixed-size array: when the tail reaches the end of the array, new elements are stored again
at the beginning, reusing the slots freed by previously removed elements.

### 🎯 Learning Objectives

- Getting started with Java and the NetBeans environment
- Defining a contract with an **interface** and implementing it in a class
- Implementing a circular buffer with modular arithmetic
- Handling error cases (full / empty queue) with exceptions

### 🧩 Classes Implemented

- **ICola**: Interface with the queue operations: `acola`, `desacola`, `primero`, `getNum`
- **Cola**: Circular queue. `head` points to the first element and `tail` to the next free slot; both advance with `(pos + 1) % capacidad`. An element counter distinguishes the full and empty states (in both cases `head == tail`)
- **UsaCola**: Test program: a queue of capacity 4 and a 10-iteration loop that randomly inserts the iteration number or removes the first element

---

## 🧵 Practice 2 - Thread Creation: Producer and Consumers

### Description

Introduction to the two ways of creating threads in Java, using the queue from Practice 1
as a shared object. The queue becomes **ColaLenta** (slow queue): `acola` and `desacola`
sleep 100 ms between every instruction, which widens the window in which threads can
interfere with each other.

A **producer** thread inserts 10 random floats and, once it finishes, **two consumer**
threads extract numbers from the same queue at the same time. Since there is no mutual
exclusion, the consumers produce inconsistent results.

### 🎯 Learning Objectives

- Creating threads by **extending `Thread`** (Productor)
- Creating threads by **implementing `Runnable`** and wrapping them in a `Thread` (Consumidor)
- Starting threads with `start()` and waiting for them with `join()`
- Sharing one object between several threads
- Observing **race conditions** caused by the lack of mutual exclusion

### 🧩 Classes Implemented

- **ColaLenta**: Circular queue from Practice 1 with a `Thread.sleep(100)` between every instruction of `acola` and `desacola`
- **Productor**: Extends `Thread`. Inserts 10 random floats (0-100) and prints the thread id and each number
- **Consumidor**: Implements `Runnable`. Extracts 10 numbers and prints the thread id and each value
- **UsaCola**: Tests ColaLenta with a single thread, then runs one producer, waits for it, and runs two consumers at the same time

### 📊 Results

| Test | Threads | Result |
|------|---------|--------|
| ColaLenta alone | main only | ✅ Correct FIFO order |
| Producer | 1 producer | ✅ 10 numbers inserted correctly |
| Consumers | 2 consumers at once | ❌ Inconsistent: duplicated and lost values |

Example run with the two consumers (thread ids 37 and 38):

```
Identificador del hilo: 38 número extraido: 37.933395
Identificador del hilo: 37 número extraido: 37.933395
Identificador del hilo: 37 número extraido: 50.855762
Identificador del hilo: 38 número extraido: 50.855762
...
```

- Both consumers read the same `head` before either of them advances it → **the same number is extracted twice**
- Both then advance `head` → **the next number is skipped and lost**
- `numelementos` is updated by both at once, so the counter no longer matches the real content: in this run, 12 extractions were made from a queue holding 10 numbers, and 4 of the inserted numbers were never extracted

Results change on every run, depending on how the threads are scheduled.

---

## 🖼️ Practice 3 - Synchronized Queue with Graphical View

### Description

The race conditions observed in Practice 2 are fixed by making `acola` and `desacola`
**synchronized**, so only one thread at a time can modify the queue. A graphical window
(AWT `Frame` + `Canvas`) shows the queue in real time while a producer and a consumer work on it.

### 🎯 Learning Objectives

- Using `synchronized` methods to guarantee **mutual exclusion**
- Creating a window with `Frame` and drawing on it with `Canvas`
- Overriding `update` and `paint`, and using **double buffering** to avoid flickering

### 🧩 Classes Implemented

- **ColaLenta**: `acola` and `desacola` are now `synchronized`. Keeps a reference to the canvas and calls `representa` after every change and `avisa` when the queue is full or empty
- **CanvasCola**: Extends `Canvas`. Draws one box per queue slot, the `HEAD` and `TAIL` positions and the full/empty warnings. `update` only calls `paint`, which draws on an off-screen image first and then copies it to the screen
- **ColaFrame**: Extends `Frame`. Its `main` creates the window, canvas, queue and threads, waits for them with `join()`, waits 3 seconds and exits
- **Productor / Consumidor**: Both extend `Thread`

---

## ⏳ Practice 4 - Synchronization Conditions

### Description

Threads no longer fail immediately when the queue is full or empty: they **wait** for the
condition to change using `wait()`, and are woken up with `notifyAll()` every time an element
is inserted or removed.

- A producer that finds the queue full waits for a free slot. Every time a slot is freed, all
  waiting producers try again; the ones that don't get it wait again. After **3 attempts**,
  the producer gives up, throws the "queue full" exception and finishes.
- `desacola` behaves the same way when the queue is empty.
- When the consumer finishes, `main` waits 4 s (so every remaining producer is already waiting) and then
  calls `notifyAll()` on the queue 3 times, one per attempt, so the waiting producers use up their attempts, give up and the program can end. No shared flag is used.

Test: **4 producers** (15 elements each) and **1 consumer** (15 elements), all working at
random intervals between 1 and 3 seconds.

### 🎯 Learning Objectives

- Waiting for a condition with `wait()` inside a `while` loop
- Waking up waiting threads with `notifyAll()`
- Limiting the number of attempts and making threads give up
- Stopping waiting threads cleanly when no more changes will happen

### 🧩 Changes

- **ColaLenta**: `acola` and `desacola` wait with `while (condition && intentos < 3) wait();`, then check the condition again with an `if/else`: insert/extract, or give up and throw the exception. They call `notifyAll()` after every change
- **Productor**: Tries to insert 15 random floats, one every 1-3 s. If `acola` throws, the thread ends
- **Consumidor**: Extracts 15 elements, one every 1-3 s
- **ColaFrame**: Creates 4 producers and 1 consumer and starts them. Waits for the consumer, then waits 4 s and wakes up the remaining producers 3 times with `notifyAll()` (inside `synchronized (cola)`) so they give up

### 📊 Results

| Check | Result |
|-------|--------|
| No duplicated values | ✅ Each number is inserted and extracted once |
| FIFO order | ✅ Numbers are extracted in the same order they were inserted |
| Queue size | ✅ Always between 0 and 5 |
| 3 attempts | ✅ Producers give up after their third failed attempt |
| End of consumer | ✅ Remaining producers use up their attempts, give up and the program ends |

Example: two producers on their third attempt compete for the same free slot. One gets it,
the other gives up:

```
Hilo: 46: desacola 50.12721 total: 4
Hilo: 44: acola 24.66089 total: 5
Hilo: 43: desisto
Productor: 43 termina Cola llena
```

The consumer extracts its 15 elements, while the producers can't insert all of theirs
(60 elements for a single consumer), so most of them end up giving up.

---

## 🛒 Practice 5 - Synchronization Condition: Restaurant Payment Points

### Description

A ski resort restaurant has 4 payment points: all of them accept cards, and only 2 of them
also accept cash. Cash customers can only use the cash points; card customers use the card
points or, if those are busy, the cash points. When a cash point is free and there are cash
customers waiting, **cash customers have priority** over card customers.

50 customers arrive every 1-2 seconds (30% cash, 70% card). Paying takes 3-5 s in cash and
2-4 s by card. A window shows the waiting queues and who is paying at each type of point.

### 🎯 Learning Objectives

- Solving a synchronization problem with `wait()` and `notifyAll()` on a shared monitor
- Using state variables (free points, cash customers waiting) to implement **priorities**
- Creating threads with `Thread` (cash) and `Runnable` (card) in the same program
- Showing the state of a concurrent system in a `Canvas` updated from many threads

### 🧩 Classes Implemented

- **PuntosVenta**: Shared monitor. A card customer waits while there is no free card point and (no free cash point or a cash customer is waiting). Cash customers count themselves in `esperaEfectivo` while waiting, which gives them priority. Every exit calls `notifyAll()`
- **Efectivo**: Extends `Thread`. Arrives, enters, pays for 3-5 s and leaves
- **Tarjeta**: Implements `Runnable`. Same steps, paying for 2-4 s; remembers whether it used a card or a cash point
- **Generador**: `main`. Creates the window, the canvas and the shared `PuntosVenta`, launches 50 customers and waits for all of them
- **MiCanvas**: Four lists (card queue, cash queue, paying at card points, paying at cash points) drawn as boxes; card customers in blue, cash customers in red. All methods are `synchronized` because many threads update the lists while `paint` reads them
- **Elemento**: Customer id and type. Overrides `equals` so `remove()` deletes the customer by id instead of by position

### 📊 Results

- Never more than 2 customers at the card points or at the cash points
- Card customers only use a cash point when both card points are busy and no cash customer is waiting
- With faster arrivals, cash customers get a free cash point before card customers that were waiting longer

---

## 🛗 Practice 6 - Semaphores: Escalators

### Description

A shopping centre has an escalator with an up section and a down section. Each section holds
at most **4 people**, and because of a design error the whole system holds at most **7 people**
between both sections. The problem is solved using only `java.util.concurrent.Semaphore`.

50 customers arrive every 1-2 seconds, each one going up or down. Using the escalator takes
2 seconds. A window shows the waiting queues and who is on each section.

### 🎯 Learning Objectives

- Using counting semaphores (`acquire()` / `release()`) to limit how many threads use a resource
- Combining several limits: each thread takes one permit from its section and one from the total
- Taking permits in a fixed order (own section first, shared total second) so no thread holds a total permit while waiting for its section
- Sharing the semaphores between threads without a shared resource class

### 🧩 Classes Implemented

- **Subir**: Extends `Thread`. Takes a permit from `semSubida` (4) and from `semTotal` (7), goes up for 2 s and releases both
- **Bajar**: Implements `Runnable`. Same steps with `semBajada` (4) and `semTotal`
- **Generador**: `Frame` with the `main`. Creates the canvas and the three semaphores, launches 50 customers and waits for all of them
- **MiCanvas**: Four lists (queue up, queue down, up section, down section) shown as boxes, with the number of people on each section and in total

### 📊 Results

- With fast arrivals, never more than 4 people on a section and never more than 7 in total
- All 50 customers finish and the program ends

---

## 🛷 Practice 7 - Thread Pools: Sled Slopes

### Description

A ski resort has two sled slopes: one for single sleds (up to **4** at a time) and one for
double sleds (up to **2**). Children come alone or in pairs. Each one uses its own slope, but a
child alone who finds the single slope full may use the double slope **if no pair is waiting**
for it, so pairs have priority on their slope.

50 arrivals, one every 0.5 seconds (60% single, 40% pairs). Instead of creating a thread for
each child, tasks are sent to two fixed-size **thread pools**: 7 threads for single children
and 5 for pairs. Each single child returns the seconds it spent on the slope, and the total is
shown at the end. A window shows the waiting queues and the occupation of both slopes.

### 🎯 Learning Objectives

- Running tasks with `ExecutorService` and `Executors.newFixedThreadPool` instead of creating threads
- Returning a value from a task with `Callable<Integer>` and collecting it with `Future.get()`
- Waiting for tasks with `Future.get()` and closing pools with `shutdown()`
- Reusing the monitor pattern (`wait()` / `notifyAll()` with a waiting counter) to give priority to one type of client

### 🧩 Classes Implemented

- **Pistas**: Shared monitor. A single child waits while its slope is full and (the double slope is full or a pair is waiting). Pairs count themselves in `esperaPareja` while waiting, which gives them priority. Every exit calls `notifyAll()`
- **Individual**: Implements `Callable<Integer>`. Goes down for 3-5 s on the single or the double slope and returns the seconds spent
- **Pareja**: Implements `Runnable`. Goes down the double slope for 2-4 s
- **Generador**: `main`. Creates the window, the canvas, the shared `Pistas` and the two pools; submits 50 tasks keeping their `Future`s, shuts the pools down, waits for every task and adds up the seconds returned by the single children
- **MiCanvas**: Queues and slopes drawn as boxes; single children in blue, pairs in red
- **Elemento**: Child id and type. Overrides `equals` so `remove()` deletes by id

### 📊 Results

- Never more than 7 single children and 5 pairs active at the same time (pool sizes)
- No single child uses the double slope while a pair is waiting, nor while its own slope has room
- All tasks finish and the total time of the single children is printed (e.g. 132 seconds)

---

## 🎿 Practice 8 - Locks and Conditions: Ski Equipment Rental

### Description

Customers without equipment rent it by going through three zones in order: **boots**, **suit**,
and finally **skis** or **snowboard** (one zone each). Each zone holds at most **2** customers.
In the boots zone, the type with **more customers waiting** goes first (ties go to skiers).
A customer who finishes a zone keeps their place until there is room in the next one.

20 customers arrive every 1-2 seconds (60% skis, 40% snowboard), spending 2-3 s in each zone.
Synchronization uses `ReentrantLock` and `Condition`, **without `signalAll()`**. A window shows
the boots queue and the occupation of every zone.

### 🎯 Learning Objectives

- Using `ReentrantLock` with `lock()` / `unlock()` in a `try/finally` instead of `synchronized`
- Using one `Condition` per waiting reason, with `await()` and `signal()`
- Implementing a priority based on queue lengths waking only one thread at a time
- Moving through chained resources: taking the next zone before releasing the current one

### 🧩 Classes Implemented

- **Equipamiento**: Shared monitor with a lock and five conditions (boots for skiers, boots for snowboarders, suit, skis, snowboard). A skier waits at the boots while there is no room or more snowboarders are waiting, and vice versa. `despiertaBotas()` signals the type with priority when a place is freed, when a place is still free after entering, and when someone arrives to a free place that is not their turn
- **Esquis**: Extends `Thread`. Boots → suit → skis, taking the next zone before leaving the current one
- **Tabla**: Implements `Runnable`. Boots → suit → snowboard
- **Generador**: `main`. Creates the window, the canvas and the shared `Equipamiento`, launches 20 customers and waits for all of them
- **MiCanvas**: Boots queue (with the number of each type waiting) and the four zones; skiers in blue, snowboarders in red, `[n]` for customers waiting to move to the next zone
- **Elemento**: Customer id and type. Overrides `equals` so `remove()` deletes by id
- **Clase_P8**: Class example, corrected to use `ReentrantLock` and `Condition`

### 📊 Results

- Never more than 2 customers in any zone
- With fast arrivals, the boots queue always serves the type with more customers waiting
- All 20 customers finish and the program ends

---

## 🎅 Practice 9 - Java RMI: Turnstiles to Visit the Royal Mailman

### Description

At Christmas, a shopping centre controls access to the royal mailman's room with **three
turnstiles side by side**. Children walking can use any turnstile, but strollers and
wheelchairs need **two adjacent turnstiles** (0-1 or 1-2) because the central separation
has to be removed.

20 visitors arrive every 1-2 seconds (75% walking, 25% stroller/wheelchair), spending 3-5 s
and 4-6 s in the turnstiles. Synchronization uses `ReentrantLock` and `Condition`. The
turnstiles object is also published with **Java RMI**, so a separate project, `ChicoRemoto`,
can act as a walking child that uses the same turnstiles remotely.

### 🎯 Learning Objectives

- Invoking methods on a remote object with Java RMI
- Defining a remote interface (`extends Remote`, methods `throws RemoteException`) shared by server and client
- Publishing an object with `UnicastRemoteObject`, `LocateRegistry.createRegistry()` and `rebind()`
- Finding it from another program with `Naming.lookup()`
- Managing resources that must be taken in adjacent pairs

### 🧩 Classes Implemented

- **ITornos**: Remote interface with `entraSimple` and `saleSimple` (only walking children can access remotely). Same file and package in both projects
- **Tornos**: `extends UnicastRemoteObject implements ITornos`. Keeps which turnstiles are free; strollers always take turnstile 1 plus 0 or 2; walking children take the side turnstiles first so the middle one stays free for strollers. Lock with two conditions and waiting counters
- **Normal**: Extends `Thread`. Uses one turnstile for 3-5 s
- **Especial**: Implements `Runnable`. Uses two adjacent turnstiles for 4-6 s
- **Generador**: `main`. Creates the window, the canvas and `Tornos`, publishes it in an RMI registry on port 2026, launches 20 visitors, waits for them and keeps the server alive until Enter is pressed
- **MiCanvas**: Writes both queues and the occupation of each turnstile (`S7` walking child, `C3` stroller in two turnstiles)
- **ChicoRemoto** (separate project): looks up the turnstiles with `Naming.lookup` and goes through one as a walking child
- **Clase_P9 / cliente**: Class example of an RMI server and client sharing a remote counter

### 📊 Results

- Never two visitors in the same turnstile; strollers always use two adjacent ones
- Several `ChicoRemoto` clients can run at the same time while the server is running, competing with local visitors
- All visitors finish

---

## 💻 Technologies Used

- **Language:** Java
- **IDE:** NetBeans

## 🚀 How to Run

1. Clone the repository
2. In NetBeans, open the project of the practice you want (*File → Open Project*):
   - Practice 1: `Practica1_PCD/P1/Practica1`
   - Practice 2: `Practica2_PCD/P2_PCD`
   - Practice 3: `Practica3_PCD/P3_PCD/Practica3`
   - Practice 4: `Practica4_PCD/P4_PCD/Practica4`
   - Practice 5: `Practica5_PCD/P5_PCD`
   - Practice 6: `Practica6_PCD/P6_PCD`
   - Practice 7: `Practica7_PCD/P7_PCD`
   - Practice 8: `Practica8_PCD/P8_PCD`
   - Practice 9: `Practica9_PCD/P9_PCD` (server) and `Practica9_PCD/ChicoRemoto` (remote client, run it while the server is running)
3. Run `UsaCola.java` (Practices 1-2), `ColaFrame.java` (Practices 3-4) or `Generador.java` (Practices 5-9)
