package app.cash.paykit.core;

import android.content.Context;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import hb.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CashAppPayInitializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lapp/cash/paykit/core/CashAppPayInitializer;", "Lja/a;", "Lhb/c;", "<init>", "()V", "Landroid/content/Context;", "context", "create", "(Landroid/content/Context;)Lhb/c;", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CashAppPayInitializer implements ja.a<c> {

    /* JADX INFO: compiled from: CashAppPayInitializer.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"app/cash/paykit/core/CashAppPayInitializer$a", "Lhb/c;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements c {
        a() {
        }
    }

    @Override // ja.a
    public List<Class<? extends ja.a<?>>> dependencies() {
        return u.n();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // ja.a
    public c create(Context context) {
        s.i(context, "context");
        jb.a aVar = jb.a.f41680a;
        Context applicationContext = context.getApplicationContext();
        s.h(applicationContext, "context.applicationContext");
        aVar.b(applicationContext);
        return new a();
    }
}
