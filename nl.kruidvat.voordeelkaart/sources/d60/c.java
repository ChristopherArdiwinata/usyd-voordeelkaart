package d60;

import d60.d;

/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f23236a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f23237b;

        static {
            d.a aVar = d.f23239c;
            f23237b = (~(aVar.i() | aVar.d())) & aVar.b();
        }

        private a() {
        }

        @Override // d60.c
        public int a() {
            return f23237b;
        }
    }

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f23238a = new b();

        private b() {
        }

        @Override // d60.c
        public int a() {
            return 0;
        }
    }

    public abstract int a();

    public String toString() {
        return getClass().getSimpleName();
    }
}
