package kotlin;

import com.adyen.threeds2.R;
import i2.c4;
import i2.h0;
import i2.l;
import kotlin.Metadata;
import l30.j0;
import l6.s;
import o4.e;
import o4.m;
import s4.f;
import z30.p;

/* JADX INFO: renamed from: h2.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimationModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a?\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\f\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0018\u0010\u0010\u001a\u00020\r*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lo4/m;", "Li2/h0;", "Ll6/s;", "animationSpec", "Lkotlin/Function2;", "Ll30/j0;", "finishedListener", "a", "(Lo4/m;Li2/h0;Lz30/p;)Lo4/m;", "J", "c", "()J", "InvalidSize", "", "d", "(J)Z", "isValid", "animation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2229o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f33927a;

    static {
        long j11 = Integer.MIN_VALUE;
        f33927a = s.c((j11 & 4294967295L) | (j11 << 32));
    }

    public static final m a(m mVar, h0<s> h0Var, p<? super s, ? super s, j0> pVar) {
        return f.b(mVar).x(new C2210h1(h0Var, e.INSTANCE.o(), pVar));
    }

    public static /* synthetic */ m b(m mVar, h0 h0Var, p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h0Var = l.j(0.0f, 400.0f, s.b(c4.d(s.INSTANCE)), 1, null);
        }
        if ((i11 & 2) != 0) {
            pVar = null;
        }
        return a(mVar, h0Var, pVar);
    }

    public static final long c() {
        return f33927a;
    }

    public static final boolean d(long j11) {
        return !s.e(j11, f33927a);
    }
}
