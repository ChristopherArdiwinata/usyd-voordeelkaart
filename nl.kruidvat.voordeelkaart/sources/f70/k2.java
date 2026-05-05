package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: MainCoroutineDispatcher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0005¢\u0006\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lf70/k2;", "Lf70/k0;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "parallelism", "name", "V1", "(ILjava/lang/String;)Lf70/k0;", "Y1", "X1", "()Lf70/k2;", "immediate", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class k2 extends k0 {
    @Override // f70.k0
    public k0 V1(int parallelism, String name) {
        k70.l.a(parallelism);
        return k70.l.b(this, name);
    }

    public abstract k2 X1();

    protected final String Y1() {
        k2 k2VarX1;
        k2 k2VarC = e1.c();
        if (this == k2VarC) {
            return "Dispatchers.Main";
        }
        try {
            k2VarX1 = k2VarC.X1();
        } catch (UnsupportedOperationException unused) {
            k2VarX1 = null;
        }
        if (this == k2VarX1) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // f70.k0
    public String toString() {
        String strY1 = Y1();
        if (strY1 != null) {
            return strY1;
        }
        return s0.a(this) + '@' + s0.b(this);
    }
}
