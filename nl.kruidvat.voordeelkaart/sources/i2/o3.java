package i2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l6.i;
import l6.k;
import l6.o;
import l6.s;
import u4.e;
import u4.g;
import u4.k;

/* JADX INFO: compiled from: VectorConverters.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0007\u0010\b\" \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\" \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\f\" \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\f\" \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\f\" \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\f\" \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\f\" \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\f\" \u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\f\" \u0010'\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\f\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0006*\u00020(8F¢\u0006\u0006\u001a\u0004\b)\u0010*\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\u0006*\u00020,8F¢\u0006\u0006\u001a\u0004\b-\u0010.\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0\u0006*\u00020/8F¢\u0006\u0006\u001a\u0004\b0\u00101\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\u0006*\u0002028F¢\u0006\u0006\u001a\u0004\b3\u00104\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0006*\u0002058F¢\u0006\u0006\u001a\u0004\b6\u00107\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150\u0006*\u0002088F¢\u0006\u0006\u001a\u0004\b\u0000\u00109\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00150\u0006*\u00020:8F¢\u0006\u0006\u001a\u0004\b;\u0010<\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00150\u0006*\u00020=8F¢\u0006\u0006\u001a\u0004\b>\u0010?\"!\u0010+\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00150\u0006*\u00020@8F¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006C"}, d2 = {"T", "Li2/s;", "V", "Lkotlin/Function1;", "convertToVector", "convertFromVector", "Li2/u2;", "K", "(Lz30/l;Lz30/l;)Li2/u2;", "", "Li2/o;", "a", "Li2/u2;", "FloatToVector", "", "b", "IntToVector", "Ll6/i;", "c", "DpToVector", "Ll6/k;", "Li2/p;", "d", "DpOffsetToVector", "Lu4/k;", "e", "SizeToVector", "Lu4/e;", "f", "OffsetToVector", "Ll6/o;", "g", "IntOffsetToVector", "Ll6/s;", "h", "IntSizeToVector", "Lu4/g;", "Li2/r;", "i", "RectToVector", "Lkotlin/Float$Companion;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Lkotlin/jvm/internal/l;)Li2/u2;", "VectorConverter", "Lkotlin/Int$Companion;", "M", "(Lkotlin/jvm/internal/r;)Li2/u2;", "Lu4/g$a;", m20.a.f49005b, "(Lu4/g$a;)Li2/u2;", "Ll6/i$a;", "N", "(Ll6/i$a;)Li2/u2;", "Ll6/k$a;", "O", "(Ll6/k$a;)Li2/u2;", "Lu4/k$a;", "(Lu4/k$a;)Li2/u2;", "Lu4/e$a;", "R", "(Lu4/e$a;)Li2/u2;", "Ll6/o$a;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Ll6/o$a;)Li2/u2;", "Ll6/s$a;", "Q", "(Ll6/s$a;)Li2/u2;", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u2<Float, o> f36286a = K(new z30.l() { // from class: i2.w2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.w(((Float) obj).floatValue());
        }
    }, new z30.l() { // from class: i2.n3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return Float.valueOf(o3.x((o) obj));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final u2<Integer, o> f36287b = K(new z30.l() { // from class: i2.x2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.C(((Integer) obj).intValue());
        }
    }, new z30.l() { // from class: i2.y2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return Integer.valueOf(o3.D((o) obj));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final u2<l6.i, o> f36288c = K(new z30.l() { // from class: i2.z2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.u((l6.i) obj);
        }
    }, new z30.l() { // from class: i2.a3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.v((o) obj);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final u2<l6.k, p> f36289d = K(new z30.l() { // from class: i2.b3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.s((l6.k) obj);
        }
    }, new z30.l() { // from class: i2.c3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.t((p) obj);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final u2<u4.k, p> f36290e = K(new z30.l() { // from class: i2.d3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.I((u4.k) obj);
        }
    }, new z30.l() { // from class: i2.e3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.J((p) obj);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final u2<u4.e, p> f36291f = K(new z30.l() { // from class: i2.f3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.E((u4.e) obj);
        }
    }, new z30.l() { // from class: i2.g3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.F((p) obj);
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final u2<l6.o, p> f36292g = K(new z30.l() { // from class: i2.h3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.y((l6.o) obj);
        }
    }, new z30.l() { // from class: i2.i3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.z((p) obj);
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final u2<l6.s, p> f36293h = K(new z30.l() { // from class: i2.j3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.A((l6.s) obj);
        }
    }, new z30.l() { // from class: i2.k3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.B((p) obj);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final u2<u4.g, r> f36294i = K(new z30.l() { // from class: i2.l3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.G((u4.g) obj);
        }
    }, new z30.l() { // from class: i2.m3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o3.H((r) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final p A(l6.s sVar) {
        return new p((int) (sVar.getPackedValue() >> 32), (int) (sVar.getPackedValue() & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l6.s B(p pVar) {
        int iRound = Math.round(pVar.getV1());
        if (iRound < 0) {
            iRound = 0;
        }
        int iRound2 = Math.round(pVar.getV2());
        return l6.s.b(l6.s.c((((long) (iRound2 >= 0 ? iRound2 : 0)) & 4294967295L) | (((long) iRound) << 32)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o C(int i11) {
        return new o(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int D(o oVar) {
        return (int) oVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p E(u4.e eVar) {
        return new p(Float.intBitsToFloat((int) (eVar.getPackedValue() >> 32)), Float.intBitsToFloat((int) (eVar.getPackedValue() & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.e F(p pVar) {
        float v12 = pVar.getV1();
        float v22 = pVar.getV2();
        return u4.e.d(u4.e.e((((long) Float.floatToRawIntBits(v12)) << 32) | (((long) Float.floatToRawIntBits(v22)) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r G(u4.g gVar) {
        return new r(gVar.getLeft(), gVar.getTop(), gVar.getRight(), gVar.getBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.g H(r rVar) {
        return new u4.g(rVar.getV1(), rVar.getV2(), rVar.getV3(), rVar.getV4());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p I(u4.k kVar) {
        return new p(Float.intBitsToFloat((int) (kVar.getPackedValue() >> 32)), Float.intBitsToFloat((int) (kVar.getPackedValue() & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.k J(p pVar) {
        float v12 = pVar.getV1();
        float v22 = pVar.getV2();
        return u4.k.c(u4.k.d((((long) Float.floatToRawIntBits(v12)) << 32) | (((long) Float.floatToRawIntBits(v22)) & 4294967295L)));
    }

    public static final <T, V extends s> u2<T, V> K(z30.l<? super T, ? extends V> lVar, z30.l<? super V, ? extends T> lVar2) {
        return new v2(lVar, lVar2);
    }

    public static final u2<Float, o> L(kotlin.jvm.internal.l lVar) {
        return f36286a;
    }

    public static final u2<Integer, o> M(kotlin.jvm.internal.r rVar) {
        return f36287b;
    }

    public static final u2<l6.i, o> N(i.Companion companion) {
        return f36288c;
    }

    public static final u2<l6.k, p> O(k.Companion companion) {
        return f36289d;
    }

    public static final u2<l6.o, p> P(o.Companion companion) {
        return f36292g;
    }

    public static final u2<l6.s, p> Q(s.Companion companion) {
        return f36293h;
    }

    public static final u2<u4.e, p> R(e.Companion companion) {
        return f36291f;
    }

    public static final u2<u4.g, r> S(g.Companion companion) {
        return f36294i;
    }

    public static final u2<u4.k, p> T(k.Companion companion) {
        return f36290e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p s(l6.k kVar) {
        return new p(l6.k.e(kVar.getPackedValue()), l6.k.f(kVar.getPackedValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l6.k t(p pVar) {
        float fJ = l6.i.j(pVar.getV1());
        float fJ2 = l6.i.j(pVar.getV2());
        return l6.k.a(l6.k.b((((long) Float.floatToRawIntBits(fJ)) << 32) | (((long) Float.floatToRawIntBits(fJ2)) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o u(l6.i iVar) {
        return new o(iVar.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l6.i v(o oVar) {
        return l6.i.d(l6.i.j(oVar.getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o w(float f11) {
        return new o(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float x(o oVar) {
        return oVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p y(l6.o oVar) {
        return new p(l6.o.i(oVar.getPackedValue()), l6.o.j(oVar.getPackedValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l6.o z(p pVar) {
        return l6.o.c(l6.o.d((((long) Math.round(pVar.getV1())) << 32) | (((long) Math.round(pVar.getV2())) & 4294967295L)));
    }
}
