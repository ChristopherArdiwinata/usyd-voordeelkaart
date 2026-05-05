package s4;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2414l;
import kotlin.Metadata;
import v4.s1;

/* JADX INFO: compiled from: PainterModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aM\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lo4/m;", "Lz4/c;", "painter", "", "sizeToIntrinsics", "Lo4/e;", "alignment", "Ll5/l;", "contentScale", "", "alpha", "Lv4/s1;", "colorFilter", "a", "(Lo4/m;Lz4/c;ZLo4/e;Ll5/l;FLv4/s1;)Lo4/m;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {
    public static final o4.m a(o4.m mVar, z4.c cVar, boolean z11, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var) {
        return mVar.x(new PainterElement(cVar, z11, eVar, interfaceC2414l, f11, s1Var));
    }

    public static /* synthetic */ o4.m b(o4.m mVar, z4.c cVar, boolean z11, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        boolean z12 = z11;
        if ((i11 & 4) != 0) {
            eVar = o4.e.INSTANCE.e();
        }
        o4.e eVar2 = eVar;
        if ((i11 & 8) != 0) {
            interfaceC2414l = InterfaceC2414l.INSTANCE.f();
        }
        InterfaceC2414l interfaceC2414l2 = interfaceC2414l;
        if ((i11 & 16) != 0) {
            f11 = 1.0f;
        }
        float f12 = f11;
        if ((i11 & 32) != 0) {
            s1Var = null;
        }
        return a(mVar, cVar, z12, eVar2, interfaceC2414l2, f12, s1Var);
    }
}
