package fj0;

import android.app.Application;
import android.content.Context;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import org.koin.core.error.NoDefinitionFoundException;

/* JADX INFO: compiled from: ModuleExt.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lxj0/a;", "Landroid/content/Context;", "b", "(Lxj0/a;)Landroid/content/Context;", "Landroid/app/Application;", "a", "(Lxj0/a;)Landroid/app/Application;", "koin-android_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final Application a(xj0.a aVar) throws dj0.a {
        s.i(aVar, "<this>");
        try {
            return (Application) aVar.b(o0.c(Application.class), null, null);
        } catch (NoDefinitionFoundException unused) {
            throw new dj0.a("Can't resolve Application instance. Please use androidContext() function in your KoinApplication configuration.");
        }
    }

    public static final Context b(xj0.a aVar) throws dj0.a {
        s.i(aVar, "<this>");
        try {
            return (Context) aVar.b(o0.c(Context.class), null, null);
        } catch (NoDefinitionFoundException unused) {
            throw new dj0.a("Can't resolve Context instance. Please use androidContext() function in your KoinApplication configuration.");
        }
    }
}
