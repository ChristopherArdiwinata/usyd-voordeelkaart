package androidx.concurrent.futures;

import androidx.annotation.NonNull;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: AbstractResolvableFuture.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<V> implements com.google.common.util.concurrent.f<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f5269d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f5270e = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final b f5271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f5272g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile Object f5273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile e f5274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile i f5275c;

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static abstract class b {
        private b() {
        }

        abstract boolean a(a<?> aVar, e eVar, e eVar2);

        abstract boolean b(a<?> aVar, Object obj, Object obj2);

        abstract boolean c(a<?> aVar, i iVar, i iVar2);

        abstract void d(i iVar, i iVar2);

        abstract void e(i iVar, Thread thread);
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f5276c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f5277d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f5278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f5279b;

        static {
            if (a.f5269d) {
                f5277d = null;
                f5276c = null;
            } else {
                f5277d = new c(false, null);
                f5276c = new c(true, null);
            }
        }

        c(boolean z11, Throwable th2) {
            this.f5278a = z11;
            this.f5279b = th2;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f5280b = new d(new C0061a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f5281a;

        /* JADX INFO: renamed from: androidx.concurrent.futures.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractResolvableFuture.java */
        class C0061a extends Throwable {
            C0061a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th2) {
            this.f5281a = (Throwable) a.d(th2);
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f5282d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f5283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f5284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f5285c;

        e(Runnable runnable, Executor executor) {
            this.f5283a = runnable;
            this.f5284b = executor;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, Thread> f5286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, i> f5287b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, i> f5288c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, e> f5289d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, Object> f5290e;

        f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f5286a = atomicReferenceFieldUpdater;
            this.f5287b = atomicReferenceFieldUpdater2;
            this.f5288c = atomicReferenceFieldUpdater3;
            this.f5289d = atomicReferenceFieldUpdater4;
            this.f5290e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f5289d, aVar, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f5290e, aVar, obj, obj2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            return androidx.concurrent.futures.b.a(this.f5288c, aVar, iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void d(i iVar, i iVar2) {
            this.f5287b.lazySet(iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void e(i iVar, Thread thread) {
            this.f5286a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<V> f5291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.util.concurrent.f<? extends V> f5292b;
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class h extends b {
        h() {
            super();
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f5274b != eVar) {
                        return false;
                    }
                    aVar.f5274b = eVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f5273a != obj) {
                        return false;
                    }
                    aVar.f5273a = obj2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f5275c != iVar) {
                        return false;
                    }
                    aVar.f5275c = iVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        void d(i iVar, i iVar2) {
            iVar.f5295b = iVar2;
        }

        @Override // androidx.concurrent.futures.a.b
        void e(i iVar, Thread thread) {
            iVar.f5294a = thread;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final i f5293c = new i(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f5294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile i f5295b;

        i(boolean z11) {
        }

        void a(i iVar) {
            a.f5271f.d(this, iVar);
        }

        void b() {
            Thread thread = this.f5294a;
            if (thread != null) {
                this.f5294a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            a.f5271f.e(this, Thread.currentThread());
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, i.class, "c"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "a"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            hVar = new h();
        }
        f5271f = hVar;
        if (th != null) {
            f5270e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f5272g = new Object();
    }

    protected a() {
    }

    private void a(StringBuilder sb2) {
        try {
            Object objN = n(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(u(objN));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e11) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e11.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e12) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e12.getCause());
            sb2.append("]");
        }
    }

    private static CancellationException c(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    @NonNull
    static <T> T d(T t11) {
        t11.getClass();
        return t11;
    }

    private e i(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f5274b;
        } while (!f5271f.a(this, eVar2, e.f5282d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f5285c;
            eVar4.f5285c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static void j(a<?> aVar) {
        e eVar = null;
        while (true) {
            aVar.q();
            aVar.b();
            e eVarI = aVar.i(eVar);
            while (eVarI != null) {
                eVar = eVarI.f5285c;
                Runnable runnable = eVarI.f5283a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.f5291a;
                    if (aVar.f5273a == gVar) {
                        if (f5271f.b(aVar, gVar, m(gVar.f5292b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    k(runnable, eVarI.f5284b);
                }
                eVarI = eVar;
            }
            return;
        }
    }

    private static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e11) {
            f5270e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V l(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw c("Task was cancelled.", ((c) obj).f5279b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f5281a);
        }
        if (obj == f5272g) {
            return null;
        }
        return obj;
    }

    static Object m(com.google.common.util.concurrent.f<?> fVar) {
        if (fVar instanceof a) {
            Object obj = ((a) fVar).f5273a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            return cVar.f5278a ? cVar.f5279b != null ? new c(false, cVar.f5279b) : c.f5277d : obj;
        }
        boolean zIsCancelled = fVar.isCancelled();
        if ((!f5269d) && zIsCancelled) {
            return c.f5277d;
        }
        try {
            Object objN = n(fVar);
            return objN == null ? f5272g : objN;
        } catch (CancellationException e11) {
            if (zIsCancelled) {
                return new c(false, e11);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + fVar, e11));
        } catch (ExecutionException e12) {
            return new d(e12.getCause());
        } catch (Throwable th2) {
            return new d(th2);
        }
    }

    static <V> V n(Future<V> future) throws ExecutionException {
        V v11;
        boolean z11 = false;
        while (true) {
            try {
                v11 = future.get();
                break;
            } catch (InterruptedException unused) {
                z11 = true;
            } catch (Throwable th2) {
                if (z11) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
        return v11;
    }

    private void q() {
        i iVar;
        do {
            iVar = this.f5275c;
        } while (!f5271f.c(this, iVar, i.f5293c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f5295b;
        }
    }

    private void r(i iVar) {
        iVar.f5294a = null;
        while (true) {
            i iVar2 = this.f5275c;
            if (iVar2 == i.f5293c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f5295b;
                if (iVar2.f5294a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f5295b = iVar4;
                    if (iVar3.f5294a == null) {
                        break;
                    }
                } else if (!f5271f.c(this, iVar2, iVar4)) {
                    break;
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    private String u(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z11) {
        Object obj = this.f5273a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        c cVar = f5269d ? new c(z11, new CancellationException("Future.cancel() was called.")) : z11 ? c.f5276c : c.f5277d;
        a<V> aVar = this;
        boolean z12 = false;
        while (true) {
            if (f5271f.b(aVar, obj, cVar)) {
                if (z11) {
                    aVar.o();
                }
                j(aVar);
                if (!(obj instanceof g)) {
                    break;
                }
                com.google.common.util.concurrent.f<? extends V> fVar = ((g) obj).f5292b;
                if (!(fVar instanceof a)) {
                    fVar.cancel(z11);
                    break;
                }
                aVar = (a) fVar;
                obj = aVar.f5273a;
                if (!(obj == null) && !(obj instanceof g)) {
                    break;
                }
                z12 = true;
            } else {
                obj = aVar.f5273a;
                if (!(obj instanceof g)) {
                    return z12;
                }
            }
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public final V get(long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j11);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f5273a;
        if ((obj != null) && (!(obj instanceof g))) {
            return l(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f5275c;
            if (iVar != i.f5293c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f5271f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                r(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f5273a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return l(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        r(iVar2);
                    } else {
                        iVar = this.f5275c;
                    }
                } while (iVar != i.f5293c);
            }
            return l(this.f5273a);
        }
        while (nanos > 0) {
            Object obj3 = this.f5273a;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return l(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j11 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j12 = -nanos;
            long jConvert = timeUnit.convert(j12, TimeUnit.NANOSECONDS);
            long nanos2 = j12 - timeUnit.toNanos(jConvert);
            boolean z11 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z11) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z11) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // com.google.common.util.concurrent.f
    public final void h(Runnable runnable, Executor executor) {
        d(runnable);
        d(executor);
        e eVar = this.f5274b;
        if (eVar != e.f5282d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f5285c = eVar;
                if (f5271f.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f5274b;
                }
            } while (eVar != e.f5282d);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f5273a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r0 instanceof g)) & (this.f5273a != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String p() {
        Object obj = this.f5273a;
        if (obj instanceof g) {
            return "setFuture=[" + u(((g) obj).f5292b) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean s(V v11) {
        if (v11 == null) {
            v11 = (V) f5272g;
        }
        if (!f5271f.b(this, null, v11)) {
            return false;
        }
        j(this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean t(Throwable th2) {
        if (!f5271f.b(this, null, new d((Throwable) d(th2)))) {
            return false;
        }
        j(this);
        return true;
    }

    public String toString() {
        String strP;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                strP = p();
            } catch (RuntimeException e11) {
                strP = "Exception thrown from implementation: " + e11.getClass();
            }
            if (strP != null && !strP.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strP);
                sb2.append("]");
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    protected final boolean v() {
        Object obj = this.f5273a;
        return (obj instanceof c) && ((c) obj).f5278a;
    }

    protected void b() {
    }

    protected void o() {
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f5273a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return l(obj2);
            }
            i iVar = this.f5275c;
            if (iVar != i.f5293c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f5271f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f5273a;
                            } else {
                                r(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return l(obj);
                    }
                    iVar = this.f5275c;
                } while (iVar != i.f5293c);
            }
            return l(this.f5273a);
        }
        throw new InterruptedException();
    }
}
