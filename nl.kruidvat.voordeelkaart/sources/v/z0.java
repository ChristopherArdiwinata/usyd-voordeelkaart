package v;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z0 extends kotlin.jvm.internal.u implements z30.l<String, Boolean> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0 f76987b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(x0 x0Var) {
        super(1);
        this.f76987b = x0Var;
    }

    @Override // z30.l
    public Boolean invoke(String str) {
        String it = str;
        kotlin.jvm.internal.s.i(it, "it");
        x.b bVarT = this.f76987b.T();
        bVarT.getClass();
        return Boolean.valueOf(it == null ? false : bVarT.f85051c.f(it));
    }
}
