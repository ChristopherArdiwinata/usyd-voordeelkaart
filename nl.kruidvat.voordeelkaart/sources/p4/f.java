package p4;

import com.adyen.threeds2.R;
import f2.t0;
import kotlin.Metadata;
import u5.h0;

/* JADX INFO: compiled from: AndroidAutofillManager.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"Lu5/q;", "", "d", "(Lu5/q;)Z", "e", "f", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(u5.q qVar) {
        t0<h0<?>, Object> t0VarN = qVar.n();
        u5.p pVar = u5.p.f75213a;
        return t0VarN.b(pVar.k()) || qVar.n().b(pVar.m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(u5.q qVar) {
        return qVar.n().b(u5.d0.f75112a.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(u5.q qVar) {
        t0<h0<?>, Object> t0VarN = qVar.n();
        u5.p pVar = u5.p.f75213a;
        if (t0VarN.b(pVar.k()) || qVar.n().b(pVar.m())) {
            return true;
        }
        t0<h0<?>, Object> t0VarN2 = qVar.n();
        u5.d0 d0Var = u5.d0.f75112a;
        return t0VarN2.b(d0Var.e()) || qVar.n().b(d0Var.c());
    }
}
