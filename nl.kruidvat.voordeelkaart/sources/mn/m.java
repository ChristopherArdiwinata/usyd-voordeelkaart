package mn;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: SizeConfigStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public class m implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Bitmap.Config[] f49970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Bitmap.Config[] f49971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Bitmap.Config[] f49972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Bitmap.Config[] f49973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Bitmap.Config[] f49974h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f49975a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<b, Bitmap> f49976b = new g<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f49977c = new HashMap();

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f49978a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f49978a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f49978a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f49978a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f49978a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f49979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f49980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f49981c;

        public b(c cVar) {
            this.f49979a = cVar;
        }

        @Override // mn.l
        public void a() {
            this.f49979a.c(this);
        }

        public void b(int i11, Bitmap.Config config) {
            this.f49980b = i11;
            this.f49981c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f49980b == bVar.f49980b && fo.l.e(this.f49981c, bVar.f49981c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i11 = this.f49980b * 31;
            Bitmap.Config config = this.f49981c;
            return i11 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return m.h(this.f49980b, this.f49981c);
        }
    }

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    static class c extends mn.c<b> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // mn.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this);
        }

        public b e(int i11, Bitmap.Config config) {
            b bVarB = b();
            bVarB.b(i11, config);
            return bVarB;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f49970d = configArr;
        f49971e = configArr;
        f49972f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f49973g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f49974h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    private void f(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapJ = j(bitmap.getConfig());
        Integer num2 = navigableMapJ.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapJ.remove(num);
                return;
            } else {
                navigableMapJ.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + a(bitmap) + ", this: " + this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private mn.m.b g(int r9, android.graphics.Bitmap.Config r10) {
        /*
            r8 = this;
            mn.m$c r0 = r8.f49975a
            mn.m$b r0 = r0.e(r9, r10)
            android.graphics.Bitmap$Config[] r1 = i(r10)
            int r2 = r1.length
            r3 = 0
        Lc:
            if (r3 >= r2) goto L4c
            r4 = r1[r3]
            java.util.NavigableMap r5 = r8.j(r4)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            java.lang.Object r5 = r5.ceilingKey(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L49
            int r6 = r5.intValue()
            int r7 = r9 * 8
            if (r6 > r7) goto L49
            int r1 = r5.intValue()
            if (r1 != r9) goto L39
            if (r4 != 0) goto L33
            if (r10 == 0) goto L4c
            goto L39
        L33:
            boolean r9 = r4.equals(r10)
            if (r9 != 0) goto L4c
        L39:
            mn.m$c r9 = r8.f49975a
            r9.c(r0)
            mn.m$c r9 = r8.f49975a
            int r10 = r5.intValue()
            mn.m$b r9 = r9.e(r10, r4)
            return r9
        L49:
            int r3 = r3 + 1
            goto Lc
        L4c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: mn.m.g(int, android.graphics.Bitmap$Config):mn.m$b");
    }

    static String h(int i11, Bitmap.Config config) {
        return "[" + i11 + "](" + config + ")";
    }

    private static Bitmap.Config[] i(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f49971e;
        }
        int i11 = a.f49978a[config.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? new Bitmap.Config[]{config} : f49974h : f49973g : f49972f : f49970d;
    }

    private NavigableMap<Integer, Integer> j(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f49977c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f49977c.put(config, treeMap);
        return treeMap;
    }

    @Override // mn.k
    public String a(Bitmap bitmap) {
        return h(fo.l.i(bitmap), bitmap.getConfig());
    }

    @Override // mn.k
    public String b(int i11, int i12, Bitmap.Config config) {
        return h(fo.l.h(i11, i12, config), config);
    }

    @Override // mn.k
    public void c(Bitmap bitmap) {
        b bVarE = this.f49975a.e(fo.l.i(bitmap), bitmap.getConfig());
        this.f49976b.d(bVarE, bitmap);
        NavigableMap<Integer, Integer> navigableMapJ = j(bitmap.getConfig());
        Integer num = navigableMapJ.get(Integer.valueOf(bVarE.f49980b));
        navigableMapJ.put(Integer.valueOf(bVarE.f49980b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // mn.k
    public Bitmap d(int i11, int i12, Bitmap.Config config) {
        b bVarG = g(fo.l.h(i11, i12, config), config);
        Bitmap bitmapA = this.f49976b.a(bVarG);
        if (bitmapA != null) {
            f(Integer.valueOf(bVarG.f49980b), bitmapA);
            bitmapA.reconfigure(i11, i12, config);
        }
        return bitmapA;
    }

    @Override // mn.k
    public int e(Bitmap bitmap) {
        return fo.l.i(bitmap);
    }

    @Override // mn.k
    public Bitmap removeLast() {
        Bitmap bitmapF = this.f49976b.f();
        if (bitmapF != null) {
            f(Integer.valueOf(fo.l.i(bitmapF)), bitmapF);
        }
        return bitmapF;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SizeConfigStrategy{groupedMap=");
        sb2.append(this.f49976b);
        sb2.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f49977c.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append('[');
            sb2.append(entry.getValue());
            sb2.append("], ");
        }
        if (!this.f49977c.isEmpty()) {
            sb2.replace(sb2.length() - 2, sb2.length(), "");
        }
        sb2.append(")}");
        return sb2.toString();
    }
}
