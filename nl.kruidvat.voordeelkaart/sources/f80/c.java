package f80;

import android.content.Context;
import android.content.SharedPreferences;
import com.adyen.threeds2.R;
import java.security.SecureRandom;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.s;
import l30.z;
import zm.i;

/* JADX INFO: compiled from: BloomreachUUID.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lf80/c;", "", "<init>", "()V", "", "a", "()J", "Landroid/content/Context;", "context", "Ll30/s;", "", "Lzm/i;", "b", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f28311a = new c();

    private c() {
    }

    private final long a() {
        return ((new SecureRandom().nextLong() & Long.MAX_VALUE) % 8999999999999L) + 1000000000000L;
    }

    public final Object b(Context context, Continuation<? super s<String, ? extends i>> continuation) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("Bloomreach", 0);
        String string = sharedPreferences.getString("UUID", null);
        String strValueOf = string == null ? String.valueOf(a()) : string;
        kotlin.jvm.internal.s.f(sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("UUID", strValueOf);
        editorEdit.apply();
        return z.a(strValueOf, string == null ? i.NEW_USER : i.RETURNING_USER);
    }
}
