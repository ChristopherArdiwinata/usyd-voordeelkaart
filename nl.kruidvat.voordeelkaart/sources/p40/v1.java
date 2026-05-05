package p40;

import java.util.Map;

/* JADX INFO: compiled from: Visibilities.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v1 f60957a = new v1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<w1, Integer> f60958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h f60959c;

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class a extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f60960c = new a();

        private a() {
            super("inherited", false);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class b extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f60961c = new b();

        private b() {
            super("internal", false);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class c extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f60962c = new c();

        private c() {
            super("invisible_fake", false);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class d extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f60963c = new d();

        private d() {
            super("local", false);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class e extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f60964c = new e();

        private e() {
            super("private", false);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class f extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f60965c = new f();

        private f() {
            super("private_to_this", false);
        }

        @Override // p40.w1
        public String b() {
            return "private/*private to this*/";
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class g extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g f60966c = new g();

        private g() {
            super("protected", true);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class h extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final h f60967c = new h();

        private h() {
            super("public", true);
        }
    }

    /* JADX INFO: compiled from: Visibilities.kt */
    public static final class i extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i f60968c = new i();

        private i() {
            super("unknown", false);
        }
    }

    static {
        Map mapC = kotlin.collections.r0.c();
        mapC.put(f.f60965c, 0);
        mapC.put(e.f60964c, 0);
        mapC.put(b.f60961c, 1);
        mapC.put(g.f60966c, 1);
        h hVar = h.f60967c;
        mapC.put(hVar, 2);
        f60958b = kotlin.collections.r0.b(mapC);
        f60959c = hVar;
    }

    private v1() {
    }

    public final Integer a(w1 first, w1 second) {
        kotlin.jvm.internal.s.i(first, "first");
        kotlin.jvm.internal.s.i(second, "second");
        if (first == second) {
            return 0;
        }
        Map<w1, Integer> map = f60958b;
        Integer num = map.get(first);
        Integer num2 = map.get(second);
        if (num == null || num2 == null || kotlin.jvm.internal.s.e(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public final boolean b(w1 visibility) {
        kotlin.jvm.internal.s.i(visibility, "visibility");
        return visibility == e.f60964c || visibility == f.f60965c;
    }
}
