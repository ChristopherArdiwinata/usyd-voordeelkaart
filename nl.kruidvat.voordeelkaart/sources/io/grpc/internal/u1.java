package io.grpc.internal;

import io.grpc.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: PickFirstLoadBalancer.java */
/* JADX INFO: loaded from: classes5.dex */
final class u1 extends io.grpc.n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final n.e f39525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private n.i f39526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c30.n f39527i = c30.n.IDLE;

    /* JADX INFO: compiled from: PickFirstLoadBalancer.java */
    class a implements n.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n.i f39528a;

        a(n.i iVar) {
            this.f39528a = iVar;
        }

        @Override // io.grpc.n.k
        public void a(c30.o oVar) {
            u1.this.i(this.f39528a, oVar);
        }
    }

    /* JADX INFO: compiled from: PickFirstLoadBalancer.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39530a;

        static {
            int[] iArr = new int[c30.n.values().length];
            f39530a = iArr;
            try {
                iArr[c30.n.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39530a[c30.n.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39530a[c30.n.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39530a[c30.n.TRANSIENT_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: PickFirstLoadBalancer.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Boolean f39531a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Long f39532b;

        public c(Boolean bool) {
            this(bool, null);
        }

        c(Boolean bool, Long l11) {
            this.f39531a = bool;
            this.f39532b = l11;
        }
    }

    /* JADX INFO: compiled from: PickFirstLoadBalancer.java */
    private static final class d extends n.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n.f f39533a;

        d(n.f fVar) {
            this.f39533a = (n.f) ct.o.o(fVar, "result");
        }

        @Override // io.grpc.n.j
        public n.f a(n.g gVar) {
            return this.f39533a;
        }

        public String toString() {
            return ct.i.b(d.class).d("result", this.f39533a).toString();
        }
    }

    /* JADX INFO: compiled from: PickFirstLoadBalancer.java */
    private final class e extends n.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n.i f39534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f39535b = new AtomicBoolean(false);

        /* JADX INFO: compiled from: PickFirstLoadBalancer.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.f39534a.f();
            }
        }

        e(n.i iVar) {
            this.f39534a = (n.i) ct.o.o(iVar, "subchannel");
        }

        @Override // io.grpc.n.j
        public n.f a(n.g gVar) {
            if (this.f39535b.compareAndSet(false, true)) {
                u1.this.f39525g.d().execute(new a());
            }
            return n.f.g();
        }
    }

    u1(n.e eVar) {
        this.f39525g = (n.e) ct.o.o(eVar, "helper");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(n.i iVar, c30.o oVar) {
        n.j eVar;
        n.j dVar;
        c30.n nVarC = oVar.c();
        if (nVarC == c30.n.SHUTDOWN) {
            return;
        }
        c30.n nVar = c30.n.TRANSIENT_FAILURE;
        if (nVarC == nVar || nVarC == c30.n.IDLE) {
            this.f39525g.e();
        }
        if (this.f39527i == nVar) {
            if (nVarC == c30.n.CONNECTING) {
                return;
            }
            if (nVarC == c30.n.IDLE) {
                e();
                return;
            }
        }
        int i11 = b.f39530a[nVarC.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                dVar = new d(n.f.g());
            } else if (i11 == 3) {
                eVar = new d(n.f.h(iVar));
            } else {
                if (i11 != 4) {
                    throw new IllegalArgumentException("Unsupported state:" + nVarC);
                }
                dVar = new d(n.f.f(oVar.d()));
            }
            j(nVarC, dVar);
        }
        eVar = new e(iVar);
        dVar = eVar;
        j(nVarC, dVar);
    }

    private void j(c30.n nVar, n.j jVar) {
        this.f39527i = nVar;
        this.f39525g.f(nVar, jVar);
    }

    @Override // io.grpc.n
    public io.grpc.x a(n.h hVar) {
        c cVar;
        Boolean bool;
        List<io.grpc.e> listA = hVar.a();
        if (listA.isEmpty()) {
            io.grpc.x xVarQ = io.grpc.x.f39811t.q("NameResolver returned no usable address. addrs=" + hVar.a() + ", attrs=" + hVar.b());
            c(xVarQ);
            return xVarQ;
        }
        if ((hVar.c() instanceof c) && (bool = (cVar = (c) hVar.c()).f39531a) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(listA);
            Collections.shuffle(arrayList, cVar.f39532b != null ? new Random(cVar.f39532b.longValue()) : new Random());
            listA = arrayList;
        }
        n.i iVar = this.f39526h;
        if (iVar == null) {
            n.i iVarA = this.f39525g.a(n.b.d().e(listA).c());
            iVarA.h(new a(iVarA));
            this.f39526h = iVarA;
            j(c30.n.CONNECTING, new d(n.f.h(iVarA)));
            iVarA.f();
        } else {
            iVar.i(listA);
        }
        return io.grpc.x.f39796e;
    }

    @Override // io.grpc.n
    public void c(io.grpc.x xVar) {
        n.i iVar = this.f39526h;
        if (iVar != null) {
            iVar.g();
            this.f39526h = null;
        }
        j(c30.n.TRANSIENT_FAILURE, new d(n.f.f(xVar)));
    }

    @Override // io.grpc.n
    public void e() {
        n.i iVar = this.f39526h;
        if (iVar != null) {
            iVar.f();
        }
    }

    @Override // io.grpc.n
    public void f() {
        n.i iVar = this.f39526h;
        if (iVar != null) {
            iVar.g();
        }
    }
}
