package x5;

import com.adyen.threeds2.R;
import i6.f;
import i6.u;
import java.util.List;
import kotlin.Metadata;
import x5.PlatformParagraphStyle;
import x5.k;

/* JADX INFO: compiled from: Savers.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\" \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\"&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\t\" \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0004\" \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004\" \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004\"$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000*\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\"$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u0000*\u00020\u00188@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\"$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u0000*\u00020\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\u0000*\u00020\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"$\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00020\u0000*\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lk4/v;", "Lx5/h0;", "", "a", "Lk4/v;", "PlatformParagraphStyleSaver", "Lx5/k;", "b", "getEmojiSupportMatchSaver", "()Lk4/v;", "emojiSupportMatchSaver", "Li6/f;", "c", "LineBreakSaver", "Li6/u;", "d", "TextMotionSaver", "Li6/u$b;", "e", "TextMotionLinearitySaver", "Lx5/h0$a;", "y", "(Lx5/h0$a;)Lk4/v;", "Saver", "Lx5/k$a;", "x", "(Lx5/k$a;)Lk4/v;", "Li6/f$a;", "u", "(Li6/f$a;)Lk4/v;", "Li6/u$a;", "v", "(Li6/u$a;)Lk4/v;", "Li6/u$b$a;", "w", "(Li6/u$b$a;)Lk4/v;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k4.v<PlatformParagraphStyle, Object> f85859a = k4.y.e(new z30.p() { // from class: x5.v2
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return f3.m((k4.z) obj, (PlatformParagraphStyle) obj2);
        }
    }, new z30.l() { // from class: x5.w2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return f3.n(obj);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k4.v<k, Object> f85860b = k4.y.e(new z30.p() { // from class: x5.x2
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return f3.s((k4.z) obj, (k) obj2);
        }
    }, new z30.l() { // from class: x5.y2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return f3.t(obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final k4.v<i6.f, Object> f85861c = k4.y.e(new z30.p() { // from class: x5.z2
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return f3.k((k4.z) obj, (i6.f) obj2);
        }
    }, new z30.l() { // from class: x5.a3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return f3.l(obj);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final k4.v<i6.u, Object> f85862d = k4.y.e(new z30.p() { // from class: x5.b3
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return f3.q((k4.z) obj, (i6.u) obj2);
        }
    }, new z30.l() { // from class: x5.c3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return f3.r(obj);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final k4.v<u.b, Object> f85863e = k4.y.e(new z30.p() { // from class: x5.d3
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return f3.o((k4.z) obj, (u.b) obj2);
        }
    }, new z30.l() { // from class: x5.e3
        @Override // z30.l
        public final Object invoke(Object obj) {
            return f3.p(obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k(k4.z zVar, i6.f fVar) {
        return Integer.valueOf(fVar.getMask());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i6.f l(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Int");
        return i6.f.c(i6.f.d(((Integer) obj).intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m(k4.z zVar, PlatformParagraphStyle platformParagraphStyle) {
        return kotlin.collections.u.g(u2.S1(Boolean.valueOf(platformParagraphStyle.getIncludeFontPadding())), u2.T1(k.d(platformParagraphStyle.getEmojiSupportMatch()), x(k.INSTANCE), zVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlatformParagraphStyle n(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Boolean bool = obj2 != null ? (Boolean) obj2 : null;
        kotlin.jvm.internal.s.f(bool);
        boolean zBooleanValue = bool.booleanValue();
        Object obj3 = list.get(1);
        k4.v<k, Object> vVarX = x(k.INSTANCE);
        k kVarA = ((!kotlin.jvm.internal.s.e(obj3, Boolean.FALSE) || (vVarX instanceof w)) && obj3 != null) ? vVarX.a(obj3) : null;
        kotlin.jvm.internal.s.f(kVarA);
        return new PlatformParagraphStyle(kVarA.getValue(), zBooleanValue, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object o(k4.z zVar, u.b bVar) {
        return Integer.valueOf(bVar.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u.b p(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Int");
        return u.b.d(u.b.e(((Integer) obj).intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object q(k4.z zVar, i6.u uVar) {
        return kotlin.collections.u.g(u2.T1(u.b.d(uVar.getLinearity()), w(u.b.INSTANCE), zVar), u2.S1(Boolean.valueOf(uVar.getSubpixelTextPositioning())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i6.u r(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        k4.v<u.b, Object> vVarW = w(u.b.INSTANCE);
        u.b bVarA = ((!kotlin.jvm.internal.s.e(obj2, Boolean.FALSE) || (vVarW instanceof w)) && obj2 != null) ? vVarW.a(obj2) : null;
        kotlin.jvm.internal.s.f(bVarA);
        int value = bVarA.getValue();
        Object obj3 = list.get(1);
        Boolean bool = obj3 != null ? (Boolean) obj3 : null;
        kotlin.jvm.internal.s.f(bool);
        return new i6.u(value, bool.booleanValue(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object s(k4.z zVar, k kVar) {
        return Integer.valueOf(kVar.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k t(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.Int");
        return k.d(k.e(((Integer) obj).intValue()));
    }

    public static final k4.v<i6.f, Object> u(f.Companion companion) {
        return f85861c;
    }

    public static final k4.v<i6.u, Object> v(u.Companion companion) {
        return f85862d;
    }

    private static final k4.v<u.b, Object> w(u.b.Companion companion) {
        return f85863e;
    }

    public static final k4.v<k, Object> x(k.Companion companion) {
        return f85860b;
    }

    public static final k4.v<PlatformParagraphStyle, Object> y(PlatformParagraphStyle.Companion companion) {
        return f85859a;
    }
}
