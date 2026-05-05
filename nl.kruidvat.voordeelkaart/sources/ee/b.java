package ee;

import ae.g;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import of.FieldState;
import of.o;
import of.t;
import sf.b;
import x60.r;

/* JADX INFO: compiled from: BlikOutputData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lee/b;", "Lof/o;", "", "blikCode", "<init>", "(Ljava/lang/String;)V", "Lof/t;", "b", "(Ljava/lang/String;)Lof/t;", "Lof/l;", "a", "Lof/l;", "()Lof/l;", "blikCodeField", "", "c", "()Z", "isValid", "blik_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FieldState<String> blikCodeField;

    public b(String blikCode) {
        s.i(blikCode, "blikCode");
        this.blikCodeField = new FieldState<>(blikCode, b(blikCode));
    }

    private final t b(String blikCode) {
        try {
            if (blikCode.length() > 0) {
                Integer.parseInt(blikCode);
            }
            return blikCode.length() == 6 ? t.b.f58004a : new t.Invalid(g.f1685a, false, 2, null);
        } catch (NumberFormatException e11) {
            sf.a aVar = sf.a.ERROR;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = b.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Failed to parse blik code to Integer", e11);
            }
            return new t.Invalid(g.f1685a, false, 2, null);
        }
    }

    public final FieldState<String> a() {
        return this.blikCodeField;
    }

    public boolean c() {
        return this.blikCodeField.getValidation().a();
    }
}
