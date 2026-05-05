package yb;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2414l;
import kotlin.Metadata;
import v4.s1;

/* JADX INFO: compiled from: ContentPainterModifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lyb/e;", "Lyb/b;", "Lxb/e;", "painter", "Lo4/e;", "alignment", "Ll5/l;", "contentScale", "", "alpha", "Lv4/s1;", "colorFilter", "", "clipToBounds", "", "contentDescription", "Lxb/j;", "constraintSizeResolver", "<init>", "(Lxb/e;Lo4/e;Ll5/l;FLv4/s1;ZLjava/lang/String;Lxb/j;)V", "Ll30/j0;", "I2", "()V", "J2", "K2", "C", "Lxb/e;", "l3", "()Lxb/e;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e extends b {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final xb.e painter;

    public e(xb.e eVar, o4.e eVar2, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var, boolean z11, String str, xb.j jVar) {
        super(eVar2, interfaceC2414l, f11, s1Var, z11, str, jVar);
        this.painter = eVar;
    }

    @Override // o4.m.c
    public void I2() {
        getPainter().I(y2());
        getPainter().c();
    }

    @Override // o4.m.c
    public void J2() {
        getPainter().h();
    }

    @Override // o4.m.c
    public void K2() {
        getPainter().K(null);
    }

    @Override // yb.b
    /* JADX INFO: renamed from: l3, reason: from getter */
    public xb.e getPainter() {
        return this.painter;
    }
}
