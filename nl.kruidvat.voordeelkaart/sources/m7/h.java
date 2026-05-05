package m7;

import java.util.Locale;

/* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f49520a = new e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f49521b = new e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f49522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f49523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f49524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f49525f;

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f49526b = new a(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f49527a;

        private a(boolean z11) {
            this.f49527a = z11;
        }

        @Override // m7.h.c
        public int a(CharSequence charSequence, int i11, int i12) {
            int i13 = i12 + i11;
            boolean z11 = false;
            while (i11 < i13) {
                int iA = h.a(Character.getDirectionality(charSequence.charAt(i11)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                        i11++;
                        z11 = z11;
                    } else if (!this.f49527a) {
                        return 1;
                    }
                } else if (this.f49527a) {
                    return 0;
                }
                z11 = true;
                i11++;
                z11 = z11;
            }
            if (z11) {
                return this.f49527a ? 1 : 0;
            }
            return 2;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f49528a = new b();

        private b() {
        }

        @Override // m7.h.c
        public int a(CharSequence charSequence, int i11, int i12) {
            int i13 = i12 + i11;
            int iB = 2;
            while (i11 < i13 && iB == 2) {
                iB = h.b(Character.getDirectionality(charSequence.charAt(i11)));
                i11++;
            }
            return iB;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private interface c {
        int a(CharSequence charSequence, int i11, int i12);
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static abstract class d implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f49529a;

        d(c cVar) {
            this.f49529a = cVar;
        }

        private boolean b(CharSequence charSequence, int i11, int i12) {
            int iA = this.f49529a.a(charSequence, i11, i12);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }

        protected abstract boolean a();

        @Override // m7.g
        public boolean isRtl(CharSequence charSequence, int i11, int i12) {
            if (charSequence == null || i11 < 0 || i12 < 0 || charSequence.length() - i12 < i11) {
                throw new IllegalArgumentException();
            }
            return this.f49529a == null ? a() : b(charSequence, i11, i12);
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f49530b;

        e(c cVar, boolean z11) {
            super(cVar);
            this.f49530b = z11;
        }

        @Override // m7.h.d
        protected boolean a() {
            return this.f49530b;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f49531b = new f();

        f() {
            super(null);
        }

        @Override // m7.h.d
        protected boolean a() {
            return i.a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f49528a;
        f49522c = new e(bVar, false);
        f49523d = new e(bVar, true);
        f49524e = new e(a.f49526b, false);
        f49525f = f.f49531b;
    }

    static int a(int i11) {
        if (i11 != 0) {
            return (i11 == 1 || i11 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i11) {
        if (i11 != 0) {
            if (i11 == 1 || i11 == 2) {
                return 0;
            }
            switch (i11) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
