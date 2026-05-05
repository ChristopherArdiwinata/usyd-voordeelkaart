package s40;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k60.g2;
import k60.i2;
import k60.p2;
import p40.a;
import p40.b;
import p40.b1;
import p40.g1;
import p40.l1;
import p40.s1;
import p40.t1;
import p40.z;
import s40.u0;

/* JADX INFO: compiled from: FunctionDescriptorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class s extends n implements p40.z {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private Collection<? extends p40.z> E;
    private volatile z30.a<Collection<p40.z>> F;
    private final p40.z H;
    private final b.a L;
    private p40.z M;
    protected Map<a.InterfaceC0933a<?>, Object> N;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<l1> f67226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<s1> f67227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private k60.t0 f67228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<b1> f67229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b1 f67230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b1 f67231j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p40.e0 f67232k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p40.u f67233l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f67234m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f67235n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f67236o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f67237p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f67238q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f67239r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f67240x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f67241y;

    /* JADX INFO: compiled from: FunctionDescriptorImpl.java */
    class a implements z30.a<Collection<p40.z>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i2 f67242a;

        a(i2 i2Var) {
            this.f67242a = i2Var;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<p40.z> invoke() {
            u60.j jVar = new u60.j();
            Iterator<? extends p40.z> it = s.this.d().iterator();
            while (it.hasNext()) {
                jVar.add(it.next().c(this.f67242a));
            }
            return jVar;
        }
    }

    /* JADX INFO: compiled from: FunctionDescriptorImpl.java */
    static class b implements z30.a<List<t1>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f67244a;

        b(List list) {
            this.f67244a = list;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<t1> invoke() {
            return this.f67244a;
        }
    }

    /* JADX INFO: compiled from: FunctionDescriptorImpl.java */
    public class c implements z.a<p40.z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected g2 f67245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected p40.m f67246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected p40.e0 f67247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected p40.u f67248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected p40.z f67249e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected b.a f67250f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected List<s1> f67251g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected List<b1> f67252h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected b1 f67253i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        protected b1 f67254j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        protected k60.t0 f67255k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        protected t50.f f67256l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        protected boolean f67257m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        protected boolean f67258n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        protected boolean f67259o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        protected boolean f67260p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f67261q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List<l1> f67262r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private q40.h f67263s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f67264t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Map<a.InterfaceC0933a<?>, Object> f67265u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private Boolean f67266v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        protected boolean f67267w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ s f67268x;

        public c(s sVar, g2 g2Var, p40.m mVar, p40.e0 e0Var, p40.u uVar, b.a aVar, List<s1> list, List<b1> list2, b1 b1Var, k60.t0 t0Var, t50.f fVar) {
            if (g2Var == null) {
                u(0);
            }
            if (mVar == null) {
                u(1);
            }
            if (e0Var == null) {
                u(2);
            }
            if (uVar == null) {
                u(3);
            }
            if (aVar == null) {
                u(4);
            }
            if (list == null) {
                u(5);
            }
            if (list2 == null) {
                u(6);
            }
            if (t0Var == null) {
                u(7);
            }
            this.f67268x = sVar;
            this.f67249e = null;
            this.f67254j = sVar.f67231j;
            this.f67257m = true;
            this.f67258n = false;
            this.f67259o = false;
            this.f67260p = false;
            this.f67261q = sVar.B0();
            this.f67262r = null;
            this.f67263s = null;
            this.f67264t = sVar.E0();
            this.f67265u = new LinkedHashMap();
            this.f67266v = null;
            this.f67267w = false;
            this.f67245a = g2Var;
            this.f67246b = mVar;
            this.f67247c = e0Var;
            this.f67248d = uVar;
            this.f67250f = aVar;
            this.f67251g = list;
            this.f67252h = list2;
            this.f67253i = b1Var;
            this.f67255k = t0Var;
            this.f67256l = fVar;
        }

        private static /* synthetic */ void u(int i11) {
            String str;
            int i12;
            switch (i11) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
            switch (i11) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                    i12 = 2;
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    i12 = 3;
                    break;
            }
            Object[] objArr = new Object[i12];
            switch (i11) {
                case 1:
                    objArr[0] = "newOwner";
                    break;
                case 2:
                    objArr[0] = "newModality";
                    break;
                case 3:
                    objArr[0] = "newVisibility";
                    break;
                case 4:
                case 14:
                    objArr[0] = "kind";
                    break;
                case 5:
                    objArr[0] = "newValueParameterDescriptors";
                    break;
                case 6:
                    objArr[0] = "newContextReceiverParameters";
                    break;
                case 7:
                    objArr[0] = "newReturnType";
                    break;
                case 8:
                    objArr[0] = "owner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 10:
                    objArr[0] = "modality";
                    break;
                case 12:
                    objArr[0] = "visibility";
                    break;
                case 17:
                    objArr[0] = "name";
                    break;
                case 19:
                case 21:
                    objArr[0] = "parameters";
                    break;
                case 23:
                    objArr[0] = "type";
                    break;
                case 25:
                    objArr[0] = "contextReceiverParameters";
                    break;
                case 35:
                    objArr[0] = "additionalAnnotations";
                    break;
                case 37:
                default:
                    objArr[0] = "substitution";
                    break;
                case 39:
                    objArr[0] = "userDataKey";
                    break;
            }
            switch (i11) {
                case 9:
                    objArr[1] = "setOwner";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 11:
                    objArr[1] = "setModality";
                    break;
                case 13:
                    objArr[1] = "setVisibility";
                    break;
                case 15:
                    objArr[1] = "setKind";
                    break;
                case 16:
                    objArr[1] = "setCopyOverrides";
                    break;
                case 18:
                    objArr[1] = "setName";
                    break;
                case 20:
                    objArr[1] = "setValueParameters";
                    break;
                case 22:
                    objArr[1] = "setTypeParameters";
                    break;
                case 24:
                    objArr[1] = "setReturnType";
                    break;
                case 26:
                    objArr[1] = "setContextReceiverParameters";
                    break;
                case 27:
                    objArr[1] = "setExtensionReceiverParameter";
                    break;
                case 28:
                    objArr[1] = "setDispatchReceiverParameter";
                    break;
                case 29:
                    objArr[1] = "setOriginal";
                    break;
                case 30:
                    objArr[1] = "setSignatureChange";
                    break;
                case 31:
                    objArr[1] = "setPreserveSourceElement";
                    break;
                case 32:
                    objArr[1] = "setDropOriginalInContainingParts";
                    break;
                case 33:
                    objArr[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                case 34:
                    objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                case 36:
                    objArr[1] = "setAdditionalAnnotations";
                    break;
                case 38:
                    objArr[1] = "setSubstitution";
                    break;
                case 40:
                    objArr[1] = "putUserData";
                    break;
                case 41:
                    objArr[1] = "getSubstitution";
                    break;
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                    objArr[1] = "setJustForTypeSubstitution";
                    break;
            }
            switch (i11) {
                case 8:
                    objArr[2] = "setOwner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                    break;
                case 10:
                    objArr[2] = "setModality";
                    break;
                case 12:
                    objArr[2] = "setVisibility";
                    break;
                case 14:
                    objArr[2] = "setKind";
                    break;
                case 17:
                    objArr[2] = "setName";
                    break;
                case 19:
                    objArr[2] = "setValueParameters";
                    break;
                case 21:
                    objArr[2] = "setTypeParameters";
                    break;
                case 23:
                    objArr[2] = "setReturnType";
                    break;
                case 25:
                    objArr[2] = "setContextReceiverParameters";
                    break;
                case 35:
                    objArr[2] = "setAdditionalAnnotations";
                    break;
                case 37:
                    objArr[2] = "setSubstitution";
                    break;
                case 39:
                    objArr[2] = "putUserData";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            switch (i11) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                    throw new IllegalStateException(str2);
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    throw new IllegalArgumentException(str2);
            }
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public c e(q40.h hVar) {
            if (hVar == null) {
                u(35);
            }
            this.f67263s = hVar;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public c o(boolean z11) {
            this.f67257m = z11;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public c q(b1 b1Var) {
            this.f67254j = b1Var;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public c a() {
            this.f67260p = true;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public c s(b1 b1Var) {
            this.f67253i = b1Var;
            return this;
        }

        public c G(boolean z11) {
            this.f67266v = Boolean.valueOf(z11);
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public c g() {
            this.f67264t = true;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public c h() {
            this.f67261q = true;
            return this;
        }

        public c J(boolean z11) {
            this.f67267w = z11;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public c c(b.a aVar) {
            if (aVar == null) {
                u(14);
            }
            this.f67250f = aVar;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public c r(p40.e0 e0Var) {
            if (e0Var == null) {
                u(10);
            }
            this.f67247c = e0Var;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public c i(t50.f fVar) {
            if (fVar == null) {
                u(17);
            }
            this.f67256l = fVar;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public c j(p40.b bVar) {
            this.f67249e = (p40.z) bVar;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public c l(p40.m mVar) {
            if (mVar == null) {
                u(8);
            }
            this.f67246b = mVar;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public c m() {
            this.f67259o = true;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public c k(k60.t0 t0Var) {
            if (t0Var == null) {
                u(23);
            }
            this.f67255k = t0Var;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public c t() {
            this.f67258n = true;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public c f(g2 g2Var) {
            if (g2Var == null) {
                u(37);
            }
            this.f67245a = g2Var;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public c p(List<l1> list) {
            if (list == null) {
                u(21);
            }
            this.f67262r = list;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public c b(List<s1> list) {
            if (list == null) {
                u(19);
            }
            this.f67251g = list;
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public c n(p40.u uVar) {
            if (uVar == null) {
                u(12);
            }
            this.f67248d = uVar;
            return this;
        }

        @Override // p40.z.a
        public p40.z build() {
            return this.f67268x.L0(this);
        }

        @Override // p40.z.a
        public <V> z.a<p40.z> d(a.InterfaceC0933a<V> interfaceC0933a, V v11) {
            if (interfaceC0933a == null) {
                u(39);
            }
            this.f67265u.put(interfaceC0933a, v11);
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected s(p40.m mVar, p40.z zVar, q40.h hVar, t50.f fVar, b.a aVar, g1 g1Var) {
        super(mVar, hVar, fVar, g1Var);
        if (mVar == null) {
            e0(0);
        }
        if (hVar == null) {
            e0(1);
        }
        if (fVar == null) {
            e0(2);
        }
        if (aVar == null) {
            e0(3);
        }
        if (g1Var == null) {
            e0(4);
        }
        this.f67233l = p40.t.f60947i;
        this.f67234m = false;
        this.f67235n = false;
        this.f67236o = false;
        this.f67237p = false;
        this.f67238q = false;
        this.f67239r = false;
        this.f67240x = false;
        this.f67241y = false;
        this.A = false;
        this.B = false;
        this.C = true;
        this.D = false;
        this.E = null;
        this.F = null;
        this.M = null;
        this.N = null;
        this.H = zVar == null ? this : zVar;
        this.L = aVar;
    }

    private g1 M0(boolean z11, p40.z zVar) {
        g1 g1VarG;
        if (z11) {
            if (zVar == null) {
                zVar = J0();
            }
            g1VarG = zVar.g();
        } else {
            g1VarG = g1.f60915a;
        }
        if (g1VarG == null) {
            e0(27);
        }
        return g1VarG;
    }

    public static List<s1> N0(p40.z zVar, List<s1> list, i2 i2Var) {
        if (list == null) {
            e0(28);
        }
        if (i2Var == null) {
            e0(29);
        }
        return O0(zVar, list, i2Var, false, false, null);
    }

    public static List<s1> O0(p40.z zVar, List<s1> list, i2 i2Var, boolean z11, boolean z12, boolean[] zArr) {
        if (list == null) {
            e0(30);
        }
        if (i2Var == null) {
            e0(31);
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (s1 s1Var : list) {
            k60.t0 type = s1Var.getType();
            p2 p2Var = p2.IN_VARIANCE;
            k60.t0 t0VarQ = i2Var.q(type, p2Var);
            k60.t0 t0VarQ0 = s1Var.q0();
            k60.t0 t0VarQ2 = t0VarQ0 == null ? null : i2Var.q(t0VarQ0, p2Var);
            if (t0VarQ == null) {
                return null;
            }
            if ((t0VarQ != s1Var.getType() || t0VarQ0 != t0VarQ2) && zArr != null) {
                zArr[0] = true;
            }
            arrayList.add(u0.J0(zVar, z11 ? null : s1Var, s1Var.getIndex(), s1Var.getAnnotations(), s1Var.getName(), t0VarQ, s1Var.y0(), s1Var.m0(), s1Var.l0(), t0VarQ2, z12 ? s1Var.g() : g1.f60915a, s1Var instanceof u0.b ? new b(((u0.b) s1Var).O0()) : null));
        }
        return arrayList;
    }

    private void S0() {
        z30.a<Collection<p40.z>> aVar = this.F;
        if (aVar != null) {
            this.E = aVar.invoke();
            this.F = null;
        }
    }

    private void Z0(boolean z11) {
        this.A = z11;
    }

    private void a1(boolean z11) {
        this.f67241y = z11;
    }

    private void c1(p40.z zVar) {
        this.M = zVar;
    }

    private static /* synthetic */ void e0(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i12 = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i11) {
            case 9:
                objArr[1] = "initialize";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i11) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case 29:
            case 30:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(str2);
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p40.z
    public boolean B0() {
        return this.f67241y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void C0(Collection<? extends p40.b> collection) {
        if (collection == 0) {
            e0(17);
        }
        this.E = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((p40.z) it.next()).E0()) {
                this.A = true;
                return;
            }
        }
    }

    @Override // p40.z
    public boolean E0() {
        return this.A;
    }

    @Override // p40.z
    public boolean G0() {
        if (this.f67235n) {
            return true;
        }
        Iterator<? extends p40.z> it = J0().d().iterator();
        while (it.hasNext()) {
            if (it.next().G0()) {
                return true;
            }
        }
        return false;
    }

    public <V> V H(a.InterfaceC0933a<V> interfaceC0933a) {
        Map<a.InterfaceC0933a<?>, Object> map = this.N;
        if (map == null) {
            return null;
        }
        return (V) map.get(interfaceC0933a);
    }

    @Override // p40.a
    public b1 I() {
        return this.f67231j;
    }

    @Override // p40.b
    /* JADX INFO: renamed from: J0 */
    public p40.z Q(p40.m mVar, p40.e0 e0Var, p40.u uVar, b.a aVar, boolean z11) {
        p40.z zVarBuild = t().l(mVar).r(e0Var).n(uVar).c(aVar).o(z11).build();
        if (zVarBuild == null) {
            e0(26);
        }
        return zVarBuild;
    }

    /* JADX INFO: renamed from: K0 */
    protected abstract s n1(p40.m mVar, p40.z zVar, b.a aVar, t50.f fVar, q40.h hVar, g1 g1Var);

    protected p40.z L0(c cVar) {
        char c11;
        n0 n0Var;
        p40.z zVar;
        k60.t0 t0VarQ;
        if (cVar == null) {
            e0(25);
        }
        boolean[] zArr = new boolean[1];
        q40.h hVarA = cVar.f67263s != null ? q40.j.a(getAnnotations(), cVar.f67263s) : getAnnotations();
        p40.m mVar = cVar.f67246b;
        p40.z zVar2 = cVar.f67249e;
        s sVarK0 = n1(mVar, zVar2, cVar.f67250f, cVar.f67256l, hVarA, M0(cVar.f67259o, zVar2));
        List<l1> typeParameters = cVar.f67262r == null ? getTypeParameters() : cVar.f67262r;
        zArr[0] = (zArr[0] ? 1 : 0) | (!typeParameters.isEmpty() ? 1 : 0);
        ArrayList arrayList = new ArrayList(typeParameters.size());
        i2 i2VarC = k60.d0.c(typeParameters, cVar.f67245a, sVarK0, arrayList, zArr);
        b1 b1Var = null;
        if (i2VarC == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!cVar.f67252h.isEmpty()) {
            int i11 = 0;
            for (b1 b1Var2 : cVar.f67252h) {
                k60.t0 t0VarQ2 = i2VarC.q(b1Var2.getType(), p2.IN_VARIANCE);
                if (t0VarQ2 == null) {
                    return null;
                }
                int i12 = i11 + 1;
                arrayList2.add(w50.h.b(sVarK0, t0VarQ2, ((e60.f) b1Var2.getValue()).a(), b1Var2.getAnnotations(), i11));
                zArr[0] = (zArr[0] ? 1 : 0) | (t0VarQ2 != b1Var2.getType() ? (char) 1 : (char) 0);
                i11 = i12;
            }
        }
        b1 b1Var3 = cVar.f67253i;
        if (b1Var3 != null) {
            k60.t0 t0VarQ3 = i2VarC.q(b1Var3.getType(), p2.IN_VARIANCE);
            if (t0VarQ3 == null) {
                return null;
            }
            n0 n0Var2 = new n0(sVarK0, new e60.d(sVarK0, t0VarQ3, cVar.f67253i.getValue()), cVar.f67253i.getAnnotations());
            zArr[0] = (t0VarQ3 != cVar.f67253i.getType() ? (char) 1 : (char) 0) | (zArr[0] ? 1 : 0);
            c11 = 0;
            n0Var = n0Var2;
        } else {
            c11 = 0;
            n0Var = null;
        }
        b1 b1Var4 = cVar.f67254j;
        if (b1Var4 != null) {
            b1 b1VarC = b1Var4.c(i2VarC);
            if (b1VarC == null) {
                return null;
            }
            zArr[c11] = (zArr[c11] ? 1 : 0) | (b1VarC != cVar.f67254j ? (char) 1 : c11);
            zVar = null;
            b1Var = b1VarC;
        } else {
            zVar = null;
        }
        List<s1> listO0 = O0(sVarK0, cVar.f67251g, i2VarC, cVar.f67260p, cVar.f67259o, zArr);
        if (listO0 == null || (t0VarQ = i2VarC.q(cVar.f67255k, p2.OUT_VARIANCE)) == null) {
            return zVar;
        }
        boolean z11 = (zArr[c11] ? 1 : 0) | (t0VarQ != cVar.f67255k ? (char) 1 : c11);
        zArr[c11] = z11;
        if (z11 == 0 && cVar.f67267w) {
            return this;
        }
        sVarK0.Q0(n0Var, b1Var, arrayList2, arrayList, listO0, t0VarQ, cVar.f67247c, cVar.f67248d);
        sVarK0.e1(this.f67234m);
        sVarK0.b1(this.f67235n);
        sVarK0.W0(this.f67236o);
        sVarK0.d1(this.f67237p);
        sVarK0.h1(this.f67238q);
        sVarK0.g1(this.B);
        sVarK0.V0(this.f67239r);
        sVarK0.U0(this.f67240x);
        sVarK0.X0(this.C);
        sVarK0.a1(cVar.f67261q);
        sVarK0.Z0(cVar.f67264t);
        sVarK0.Y0(cVar.f67266v != null ? cVar.f67266v.booleanValue() : this.D);
        if (!cVar.f67265u.isEmpty() || this.N != null) {
            Map<a.InterfaceC0933a<?>, Object> map = cVar.f67265u;
            Map<a.InterfaceC0933a<?>, Object> map2 = this.N;
            if (map2 != null) {
                for (Map.Entry<a.InterfaceC0933a<?>, Object> entry : map2.entrySet()) {
                    if (!map.containsKey(entry.getKey())) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (map.size() == 1) {
                sVarK0.N = Collections.singletonMap(map.keySet().iterator().next(), map.values().iterator().next());
            } else {
                sVarK0.N = map;
            }
        }
        if (cVar.f67258n || n0() != null) {
            sVarK0.c1((n0() != null ? n0() : this).c(i2VarC));
        }
        if (cVar.f67257m && !J0().d().isEmpty()) {
            if (cVar.f67245a.f()) {
                z30.a<Collection<p40.z>> aVar = this.F;
                if (aVar != null) {
                    sVarK0.F = aVar;
                    return sVarK0;
                }
                sVarK0.C0(d());
                return sVarK0;
            }
            sVarK0.F = new a(i2VarC);
        }
        return sVarK0;
    }

    @Override // p40.a
    public b1 M() {
        return this.f67230i;
    }

    public boolean P0() {
        return this.C;
    }

    public s Q0(b1 b1Var, b1 b1Var2, List<b1> list, List<? extends l1> list2, List<s1> list3, k60.t0 t0Var, p40.e0 e0Var, p40.u uVar) {
        if (list == null) {
            e0(5);
        }
        if (list2 == null) {
            e0(6);
        }
        if (list3 == null) {
            e0(7);
        }
        if (uVar == null) {
            e0(8);
        }
        this.f67226e = kotlin.collections.u.k1(list2);
        this.f67227f = kotlin.collections.u.k1(list3);
        this.f67228g = t0Var;
        this.f67232k = e0Var;
        this.f67233l = uVar;
        this.f67230i = b1Var;
        this.f67231j = b1Var2;
        this.f67229h = list;
        for (int i11 = 0; i11 < list2.size(); i11++) {
            l1 l1Var = list2.get(i11);
            if (l1Var.getIndex() != i11) {
                throw new IllegalStateException(l1Var + " index is " + l1Var.getIndex() + " but position is " + i11);
            }
        }
        for (int i12 = 0; i12 < list3.size(); i12++) {
            s1 s1Var = list3.get(i12);
            if (s1Var.getIndex() != i12) {
                throw new IllegalStateException(s1Var + "index is " + s1Var.getIndex() + " but position is " + i12);
            }
        }
        return this;
    }

    protected c R0(i2 i2Var) {
        if (i2Var == null) {
            e0(24);
        }
        return new c(this, i2Var.k(), b(), q(), getVisibility(), getKind(), i(), u0(), M(), getReturnType(), null);
    }

    public <V> void T0(a.InterfaceC0933a<V> interfaceC0933a, Object obj) {
        if (this.N == null) {
            this.N = new LinkedHashMap();
        }
        this.N.put(interfaceC0933a, obj);
    }

    public void U0(boolean z11) {
        this.f67240x = z11;
    }

    @Override // p40.d0
    public boolean V() {
        return this.f67240x;
    }

    public void V0(boolean z11) {
        this.f67239r = z11;
    }

    public void W0(boolean z11) {
        this.f67236o = z11;
    }

    public boolean X() {
        return this.f67236o;
    }

    public void X0(boolean z11) {
        this.C = z11;
    }

    public void Y0(boolean z11) {
        this.D = z11;
    }

    public void b1(boolean z11) {
        this.f67235n = z11;
    }

    public Collection<? extends p40.z> d() {
        S0();
        Collection<? extends p40.z> collection = this.E;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection == null) {
            e0(14);
        }
        return collection;
    }

    public boolean d0() {
        return this.D;
    }

    public void d1(boolean z11) {
        this.f67237p = z11;
    }

    public void e1(boolean z11) {
        this.f67234m = z11;
    }

    public void f1(k60.t0 t0Var) {
        if (t0Var == null) {
            e0(11);
        }
        this.f67228g = t0Var;
    }

    @Override // p40.d0
    public boolean g0() {
        return this.f67239r;
    }

    public void g1(boolean z11) {
        this.B = z11;
    }

    @Override // p40.b
    public b.a getKind() {
        b.a aVar = this.L;
        if (aVar == null) {
            e0(21);
        }
        return aVar;
    }

    @Override // p40.a
    public k60.t0 getReturnType() {
        return this.f67228g;
    }

    @Override // p40.a
    public List<l1> getTypeParameters() {
        List<l1> list = this.f67226e;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // p40.q
    public p40.u getVisibility() {
        p40.u uVar = this.f67233l;
        if (uVar == null) {
            e0(16);
        }
        return uVar;
    }

    public boolean h() {
        return this.f67237p;
    }

    @Override // p40.z
    public boolean h0() {
        if (this.f67234m) {
            return true;
        }
        Iterator<? extends p40.z> it = J0().d().iterator();
        while (it.hasNext()) {
            if (it.next().h0()) {
                return true;
            }
        }
        return false;
    }

    public void h1(boolean z11) {
        this.f67238q = z11;
    }

    @Override // p40.a
    public List<s1> i() {
        List<s1> list = this.f67227f;
        if (list == null) {
            e0(19);
        }
        return list;
    }

    public void i1(p40.u uVar) {
        if (uVar == null) {
            e0(10);
        }
        this.f67233l = uVar;
    }

    public boolean isSuspend() {
        return this.B;
    }

    @Override // p40.z
    public p40.z n0() {
        return this.M;
    }

    @Override // p40.d0
    public p40.e0 q() {
        p40.e0 e0Var = this.f67232k;
        if (e0Var == null) {
            e0(15);
        }
        return e0Var;
    }

    public <R, D> R r0(p40.o<R, D> oVar, D d11) {
        return oVar.l(this, d11);
    }

    public z.a<? extends p40.z> t() {
        c cVarR0 = R0(i2.f43202b);
        if (cVarR0 == null) {
            e0(23);
        }
        return cVarR0;
    }

    @Override // p40.a
    public List<b1> u0() {
        List<b1> list = this.f67229h;
        if (list == null) {
            e0(13);
        }
        return list;
    }

    public boolean y() {
        return this.f67238q;
    }

    @Override // p40.z, p40.i1
    public p40.z c(i2 i2Var) {
        if (i2Var == null) {
            e0(22);
        }
        return i2Var.l() ? this : R0(i2Var).j(J0()).m().J(true).build();
    }

    @Override // s40.n, s40.m, p40.m
    /* JADX INFO: renamed from: a */
    public p40.z J0() {
        p40.z zVar = this.H;
        p40.z zVarA = zVar == this ? this : zVar.J0();
        if (zVarA == null) {
            e0(20);
        }
        return zVarA;
    }
}
