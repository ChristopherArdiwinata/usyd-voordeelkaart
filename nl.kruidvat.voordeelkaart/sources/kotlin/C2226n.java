package kotlin;

import com.adyen.threeds2.R;
import i2.g2;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import l6.s;

/* JADX INFO: renamed from: h2.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatedVisibility.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u0006R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, d2 = {"Lh2/n;", "Lh2/m;", "Li2/g2;", "Lh2/x;", "transition", "<init>", "(Li2/g2;)V", "a", "Li2/g2;", "()Li2/g2;", "setTransition", "Lz3/i2;", "Ll6/s;", "b", "Lz3/i2;", "()Lz3/i2;", "targetSize", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2226n implements InterfaceC2223m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private g2<EnumC2252x> transition;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<s> targetSize = C3886n5.e(s.b(s.INSTANCE.a()), null, 2, null);

    public C2226n(g2<EnumC2252x> g2Var) {
        this.transition = g2Var;
    }

    @Override // kotlin.InterfaceC2223m
    public g2<EnumC2252x> a() {
        return this.transition;
    }

    public final InterfaceC3848i2<s> b() {
        return this.targetSize;
    }
}
