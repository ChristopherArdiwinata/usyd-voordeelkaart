package kotlin;

import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l6.e;
import l6.i;
import z30.l;

/* JADX INFO: renamed from: v3.t9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SwipeToDismissBox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lv3/t9;", "", "<init>", "()V", "Lkotlin/Function1;", "", "c", "(Lz3/q;I)Lz30/l;", "positionalThreshold", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3510t9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3510t9 f79402a = new C3510t9();

    private C3510t9() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float b(e eVar, float f11) {
        return eVar.O1(i.j(56));
    }

    public final l<Float, Float> c(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1545861529, i11, -1, "androidx.compose.material3.SwipeToDismissBoxDefaults.<get-positionalThreshold> (SwipeToDismissBox.kt:362)");
        }
        interfaceC3901q.Y(-485754360);
        final e eVar = (e) interfaceC3901q.Q(c1.h());
        boolean zX = interfaceC3901q.X(eVar);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new l() { // from class: v3.s9
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Float.valueOf(C3510t9.b(eVar, ((Float) obj).floatValue()));
                }
            };
            interfaceC3901q.w(objE);
        }
        l<Float, Float> lVar = (l) objE;
        interfaceC3901q.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return lVar;
    }
}
