package t6;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import u6.i;
import u6.j;

/* JADX INFO: compiled from: State.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Integer f71256k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t6.c f71257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f71258b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected HashMap<Object, f> f71259c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected HashMap<Object, t6.e> f71260d = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    HashMap<String, ArrayList<String>> f71261e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t6.a f71262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f71263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ArrayList<Object> f71264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList<w6.e> f71265i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f71266j;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 t6.g$a, still in use, count: 1, list:
      (r0v0 t6.g$a) from 0x0044: INVOKE 
      (wrap:java.util.Map<java.lang.String, t6.g$a>:0x0040: SGET  A[WRAPPED] (LINE:65) t6.g.a.chainMap java.util.Map)
      ("spread")
      (r0v0 t6.g$a)
     INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:69)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: State.java */
    public static final class a {
        SPREAD,
        SPREAD_INSIDE,
        PACKED;

        public static Map<String, a> chainMap = new HashMap();
        public static Map<String, Integer> valueMap = new HashMap();

        static {
            chainMap.put("packed", new a());
            chainMap.put("spread_inside", new a());
            chainMap.put("spread", new a());
            valueMap.put("packed", 2);
            valueMap.put("spread_inside", 1);
            valueMap.put("spread", 0);
        }

        private a() {
        }

        public static int b(String str) {
            if (valueMap.containsKey(str)) {
                return valueMap.get(str).intValue();
            }
            return -1;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: State.java */
    public enum b {
        LEFT_TO_LEFT,
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT,
        RIGHT_TO_RIGHT,
        START_TO_START,
        START_TO_END,
        END_TO_START,
        END_TO_END,
        TOP_TO_TOP,
        TOP_TO_BOTTOM,
        TOP_TO_BASELINE,
        BOTTOM_TO_TOP,
        BOTTOM_TO_BOTTOM,
        BOTTOM_TO_BASELINE,
        BASELINE_TO_BASELINE,
        BASELINE_TO_TOP,
        BASELINE_TO_BOTTOM,
        CENTER_HORIZONTALLY,
        CENTER_VERTICALLY,
        CIRCULAR_CONSTRAINT
    }

    /* JADX INFO: compiled from: State.java */
    public enum c {
        LEFT,
        RIGHT,
        START,
        END,
        TOP,
        BOTTOM
    }

    /* JADX INFO: compiled from: State.java */
    public enum d {
        HORIZONTAL_CHAIN,
        VERTICAL_CHAIN,
        ALIGN_HORIZONTALLY,
        ALIGN_VERTICALLY,
        BARRIER,
        LAYER,
        HORIZONTAL_FLOW,
        VERTICAL_FLOW,
        GRID,
        ROW,
        COLUMN,
        FLOW
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 t6.g$e, still in use, count: 1, list:
      (r0v0 t6.g$e) from 0x0036: INVOKE 
      (wrap:java.util.Map<java.lang.String, t6.g$e>:0x0032: SGET  A[WRAPPED] (LINE:51) t6.g.e.wrapMap java.util.Map)
      ("none")
      (r0v0 t6.g$e)
     INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:55)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: State.java */
    public static final class e {
        NONE,
        CHAIN,
        ALIGNED;

        public static Map<String, e> wrapMap = new HashMap();
        public static Map<String, Integer> valueMap = new HashMap();

        static {
            wrapMap.put("none", new e());
            wrapMap.put("chain", new e());
            wrapMap.put("aligned", new e());
            valueMap.put("none", 0);
            valueMap.put("chain", 3);
            valueMap.put("aligned", 2);
        }

        private e() {
        }

        public static int b(String str) {
            if (valueMap.containsKey(str)) {
                return valueMap.get(str).intValue();
            }
            return -1;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }
    }

    public g() {
        t6.a aVar = new t6.a(this);
        this.f71262f = aVar;
        this.f71263g = 0;
        this.f71264h = new ArrayList<>();
        this.f71265i = new ArrayList<>();
        this.f71266j = true;
        Integer num = f71256k;
        aVar.b(num);
        this.f71259c.put(num, aVar);
    }

    private String g() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("__HELPER_KEY_");
        int i11 = this.f71263g;
        this.f71263g = i11 + 1;
        sb2.append(i11);
        sb2.append("__");
        return sb2.toString();
    }

    public j A() {
        return (j) n(null, d.VERTICAL_CHAIN);
    }

    public u6.h B(Object obj) {
        return l(obj, 1);
    }

    public g C(t6.d dVar) {
        return z(dVar);
    }

    public void a(w6.f fVar) {
        t6.e eVar;
        w6.j jVarU0;
        w6.j jVarU02;
        fVar.C1();
        this.f71262f.E().a(this, fVar, 0);
        this.f71262f.C().a(this, fVar, 1);
        for (Object obj : this.f71260d.keySet()) {
            w6.j jVarU03 = this.f71260d.get(obj).u0();
            if (jVarU03 != null) {
                f fVarD = this.f71259c.get(obj);
                if (fVarD == null) {
                    fVarD = d(obj);
                }
                fVarD.c(jVarU03);
            }
        }
        for (Object obj2 : this.f71259c.keySet()) {
            f fVar2 = this.f71259c.get(obj2);
            if (fVar2 != this.f71262f && (fVar2.d() instanceof t6.e) && (jVarU02 = ((t6.e) fVar2.d()).u0()) != null) {
                f fVarD2 = this.f71259c.get(obj2);
                if (fVarD2 == null) {
                    fVarD2 = d(obj2);
                }
                fVarD2.c(jVarU02);
            }
        }
        Iterator<Object> it = this.f71259c.keySet().iterator();
        while (it.hasNext()) {
            f fVar3 = this.f71259c.get(it.next());
            if (fVar3 != this.f71262f) {
                w6.e eVarA = fVar3.a();
                eVarA.J0(fVar3.getKey().toString());
                eVarA.j1(null);
                if (fVar3.d() instanceof u6.h) {
                    fVar3.apply();
                }
                fVar.c(eVarA);
            } else {
                fVar3.c(fVar);
            }
        }
        Iterator<Object> it2 = this.f71260d.keySet().iterator();
        while (it2.hasNext()) {
            t6.e eVar2 = this.f71260d.get(it2.next());
            if (eVar2.u0() != null) {
                Iterator<Object> it3 = eVar2.f71254o0.iterator();
                while (it3.hasNext()) {
                    eVar2.u0().c(this.f71259c.get(it3.next()).a());
                }
                eVar2.apply();
            } else {
                eVar2.apply();
            }
        }
        Iterator<Object> it4 = this.f71259c.keySet().iterator();
        while (it4.hasNext()) {
            f fVar4 = this.f71259c.get(it4.next());
            if (fVar4 != this.f71262f && (fVar4.d() instanceof t6.e) && (jVarU0 = (eVar = (t6.e) fVar4.d()).u0()) != null) {
                for (Object obj3 : eVar.f71254o0) {
                    f fVar5 = this.f71259c.get(obj3);
                    if (fVar5 != null) {
                        jVarU0.c(fVar5.a());
                    } else if (obj3 instanceof f) {
                        jVarU0.c(((f) obj3).a());
                    } else {
                        System.out.println("couldn't find reference for " + obj3);
                    }
                }
                fVar4.apply();
            }
        }
        for (Object obj4 : this.f71259c.keySet()) {
            f fVar6 = this.f71259c.get(obj4);
            fVar6.apply();
            w6.e eVarA2 = fVar6.a();
            if (eVarA2 != null && obj4 != null) {
                eVarA2.f83103o = obj4.toString();
            }
        }
    }

    public u6.c b(Object obj, c cVar) {
        t6.a aVarD = d(obj);
        if (aVarD.d() == null || !(aVarD.d() instanceof u6.c)) {
            u6.c cVar2 = new u6.c(this);
            cVar2.w0(cVar);
            aVarD.X(cVar2);
        }
        return (u6.c) aVarD.d();
    }

    public void c(Object obj) {
        this.f71264h.add(obj);
        this.f71266j = true;
    }

    public t6.a d(Object obj) {
        f fVarF = this.f71259c.get(obj);
        if (fVarF == null) {
            fVarF = f(obj);
            this.f71259c.put(obj, fVarF);
            fVarF.b(obj);
        }
        if (fVarF instanceof t6.a) {
            return (t6.a) fVarF;
        }
        return null;
    }

    public int e(Object obj) {
        if (obj instanceof Float) {
            return Math.round(((Float) obj).floatValue());
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    public t6.a f(Object obj) {
        return new t6.a(this);
    }

    t6.c h() {
        return this.f71257a;
    }

    public u6.f i(Object obj, boolean z11) {
        t6.a aVarD = d(obj);
        if (aVarD.d() == null || !(aVarD.d() instanceof u6.f)) {
            aVarD.X(z11 ? new u6.f(this, d.VERTICAL_FLOW) : new u6.f(this, d.HORIZONTAL_FLOW));
        }
        return (u6.f) aVarD.d();
    }

    @NonNull
    public u6.g j(@NonNull Object obj, @NonNull String str) {
        t6.a aVarD = d(obj);
        if (aVarD.d() == null || !(aVarD.d() instanceof u6.g)) {
            d dVar = d.GRID;
            if (str.charAt(0) == 'r') {
                dVar = d.ROW;
            } else if (str.charAt(0) == 'c') {
                dVar = d.COLUMN;
            }
            aVarD.X(new u6.g(this, dVar));
        }
        return (u6.g) aVarD.d();
    }

    public ArrayList<String> k(String str) {
        if (this.f71261e.containsKey(str)) {
            return this.f71261e.get(str);
        }
        return null;
    }

    public u6.h l(Object obj, int i11) {
        t6.a aVarD = d(obj);
        if (aVarD.d() == null || !(aVarD.d() instanceof u6.h)) {
            u6.h hVar = new u6.h(this);
            hVar.g(i11);
            hVar.b(obj);
            aVarD.X(hVar);
        }
        return (u6.h) aVarD.d();
    }

    public g m(t6.d dVar) {
        return w(dVar);
    }

    public t6.e n(Object obj, d dVar) {
        if (obj == null) {
            obj = g();
        }
        t6.e iVar = this.f71260d.get(obj);
        if (iVar == null) {
            switch (dVar) {
                case HORIZONTAL_CHAIN:
                    iVar = new i(this);
                    break;
                case VERTICAL_CHAIN:
                    iVar = new j(this);
                    break;
                case ALIGN_HORIZONTALLY:
                    iVar = new u6.a(this);
                    break;
                case ALIGN_VERTICALLY:
                    iVar = new u6.b(this);
                    break;
                case BARRIER:
                    iVar = new u6.c(this);
                    break;
                case LAYER:
                default:
                    iVar = new t6.e(this, dVar);
                    break;
                case HORIZONTAL_FLOW:
                case VERTICAL_FLOW:
                    iVar = new u6.f(this, dVar);
                    break;
                case GRID:
                case ROW:
                case COLUMN:
                    iVar = new u6.g(this, dVar);
                    break;
            }
            iVar.b(obj);
            this.f71260d.put(obj, iVar);
        }
        return iVar;
    }

    public i o() {
        return (i) n(null, d.HORIZONTAL_CHAIN);
    }

    public u6.h p(Object obj) {
        return l(obj, 0);
    }

    public boolean q(w6.e eVar) {
        if (this.f71266j) {
            this.f71265i.clear();
            Iterator<Object> it = this.f71264h.iterator();
            while (it.hasNext()) {
                w6.e eVarA = this.f71259c.get(it.next()).a();
                if (eVarA != null) {
                    this.f71265i.add(eVarA);
                }
            }
            this.f71266j = false;
        }
        return this.f71265i.contains(eVar);
    }

    public boolean r() {
        return !this.f71258b;
    }

    public void s(Object obj, Object obj2) {
        t6.a aVarD = d(obj);
        if (aVarD != null) {
            aVarD.e0(obj2);
        }
    }

    f t(Object obj) {
        return this.f71259c.get(obj);
    }

    public void u() {
        Iterator<Object> it = this.f71259c.keySet().iterator();
        while (it.hasNext()) {
            this.f71259c.get(it.next()).a().x0();
        }
        this.f71259c.clear();
        this.f71259c.put(f71256k, this.f71262f);
        this.f71260d.clear();
        this.f71261e.clear();
        this.f71264h.clear();
        this.f71266j = true;
    }

    public void v(t6.c cVar) {
        this.f71257a = cVar;
    }

    public g w(t6.d dVar) {
        this.f71262f.Y(dVar);
        return this;
    }

    public void x(boolean z11) {
        this.f71258b = !z11;
    }

    public void y(String str, String str2) {
        ArrayList<String> arrayList;
        t6.a aVarD = d(str);
        if (aVarD != null) {
            aVarD.b0(str2);
            if (this.f71261e.containsKey(str2)) {
                arrayList = this.f71261e.get(str2);
            } else {
                arrayList = new ArrayList<>();
                this.f71261e.put(str2, arrayList);
            }
            arrayList.add(str);
        }
    }

    public g z(t6.d dVar) {
        this.f71262f.f0(dVar);
        return this;
    }
}
