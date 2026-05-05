package sc;

import com.adyen.threeds2.R;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: fileSystems.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\"\u0018\u0010\u000e\u001a\u00020\u000b*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Ljf0/k;", "Ljf0/f0;", "file", "", "mustCreate", "Ll30/j0;", "a", "(Ljf0/k;Ljf0/f0;Z)V", "directory", "c", "(Ljf0/k;Ljf0/f0;)V", "", "d", "(Ljf0/f0;)Ljava/lang/String;", "extension", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {
    public static final void a(jf0.k kVar, jf0.f0 f0Var, boolean z11) {
        if (z11) {
            g0.h(kVar.o0(f0Var, true));
        } else {
            if (kVar.I(f0Var)) {
                return;
            }
            g0.h(kVar.n0(f0Var));
        }
    }

    public static /* synthetic */ void b(jf0.k kVar, jf0.f0 f0Var, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        a(kVar, f0Var, z11);
    }

    public static final void c(jf0.k kVar, jf0.f0 f0Var) throws IOException {
        try {
            IOException iOException = null;
            for (jf0.f0 f0Var2 : kVar.S(f0Var)) {
                try {
                    if (kVar.a0(f0Var2).getIsDirectory()) {
                        c(kVar, f0Var2);
                    }
                    kVar.A(f0Var2);
                } catch (IOException e11) {
                    if (iOException == null) {
                        iOException = e11;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final String d(jf0.f0 f0Var) {
        return x60.r.a1(f0Var.h(), com.modiface.mfecommon.utils.h.f20778d, "");
    }
}
