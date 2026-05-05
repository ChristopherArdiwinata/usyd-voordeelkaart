package kotlin;

import android.view.KeyEvent;
import c6.TextFieldValue;
import c6.i0;
import com.adyen.threeds2.R;
import f5.b;
import f5.f;
import g40.g;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.p;
import l30.j0;
import o3.g2;
import o3.h3;
import o4.k;
import o4.m;
import z30.l;
import z30.q;

/* JADX INFO: compiled from: TextFieldKeyInput.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ai\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lo4/m;", "Lc3/n3;", "state", "Lo3/g2;", "manager", "Lc6/t0;", "value", "Lkotlin/Function1;", "Ll30/j0;", "onValueChange", "", "editable", "singleLine", "Lc6/i0;", "offsetMapping", "Lc3/w6;", "undoManager", "Lc6/t;", "imeAction", "b", "(Lo4/m;Lc3/n3;Lo3/g2;Lc6/t0;Lz30/l;ZZLc6/i0;Lc3/w6;I)Lo4/m;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d5 {

    /* JADX INFO: compiled from: TextFieldKeyInput.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends p implements l<b, Boolean> {
        a(Object obj) {
            super(1, obj, b5.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Boolean invoke(b bVar) {
            return m(bVar.getNativeKeyEvent());
        }

        public final Boolean m(KeyEvent keyEvent) {
            return Boolean.valueOf(((b5) this.receiver).o(keyEvent));
        }
    }

    public static final m b(m mVar, final n3 n3Var, final g2 g2Var, final TextFieldValue textFieldValue, final l<? super TextFieldValue, j0> lVar, final boolean z11, final boolean z12, final i0 i0Var, final w6 w6Var, final int i11) {
        return k.c(mVar, null, new q() { // from class: c3.c5
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return d5.c(n3Var, g2Var, textFieldValue, z11, z12, i0Var, w6Var, lVar, i11, (m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m c(n3 n3Var, g2 g2Var, TextFieldValue textFieldValue, boolean z11, boolean z12, i0 i0Var, w6 w6Var, l lVar, int i11, m mVar, InterfaceC3901q interfaceC3901q, int i12) {
        interfaceC3901q.Y(851809892);
        if (C3804c0.m()) {
            C3804c0.q(851809892, i12, -1, "androidx.compose.foundation.text.textFieldKeyInput.<anonymous> (TextFieldKeyInput.kt:255)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = new h3();
            interfaceC3901q.w(objE);
        }
        h3 h3Var = (h3) objE;
        Object objE2 = interfaceC3901q.E();
        if (objE2 == companion.a()) {
            objE2 = new p2();
            interfaceC3901q.w(objE2);
        }
        b5 b5Var = new b5(n3Var, g2Var, textFieldValue, z11, z12, h3Var, i0Var, w6Var, (p2) objE2, null, lVar, i11, 512, null);
        m.Companion companion2 = m.INSTANCE;
        boolean zG = interfaceC3901q.G(b5Var);
        Object objE3 = interfaceC3901q.E();
        if (zG || objE3 == companion.a()) {
            objE3 = new a(b5Var);
            interfaceC3901q.w(objE3);
        }
        m mVarA = f.a(companion2, (l) ((g) objE3));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVarA;
    }
}
