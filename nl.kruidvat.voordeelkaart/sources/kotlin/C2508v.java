package kotlin;

import android.util.Log;
import androidx.constraintlayout.core.parser.b;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.i;
import s6.c;

/* JADX INFO: renamed from: o6.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Lo6/v;", "", "Ll6/i;", "value", "", "symbol", "debugName", "<init>", "(Ll6/i;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "dp", "Ll30/j0;", "c", "(F)V", "", "b", "()Z", "Landroidx/constraintlayout/core/parser/b;", "a", "()Landroidx/constraintlayout/core/parser/b;", "Ll6/i;", "Ljava/lang/String;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2508v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private i value;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String symbol;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String debugName;

    public /* synthetic */ C2508v(i iVar, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, str, str2);
    }

    public final b a() {
        i iVar = this.value;
        if (iVar != null) {
            return new s6.b(iVar.getValue());
        }
        String str = this.symbol;
        if (str != null) {
            return c.p(str);
        }
        Log.e("CCL", "DimensionDescription: Null value & symbol for " + this.debugName + ". Using WrapContent.");
        return c.p("wrap");
    }

    public final boolean b() {
        return this.value == null && this.symbol == null;
    }

    public final void c(float dp2) {
        this.value = i.d(dp2);
        this.symbol = null;
    }

    private C2508v(i iVar, String str, String str2) {
        this.value = iVar;
        this.symbol = str;
        this.debugName = str2;
    }
}
