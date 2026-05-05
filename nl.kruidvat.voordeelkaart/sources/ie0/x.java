package ie0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import uc0.MyKVStateSuccess;

/* JADX INFO: compiled from: GetDismissedBannersUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u000e2\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0004\u0012\u00020\u00050\u0001:\u0002\u000e\u000bB\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ$\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000f"}, d2 = {"Lie0/x;", "Lie0/c;", "Luc0/e;", "", "", "Lie0/x$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "params", "a", "(Lie0/x$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x extends c<uc0.e<? extends List<? extends String>>, b> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38355c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: compiled from: GetDismissedBannersUseCase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lie0/x$b;", "", "<init>", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
    }

    public x(Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        this.context = context;
    }

    public Object a(b bVar, Continuation<? super uc0.e<? extends List<String>>> continuation) {
        return new MyKVStateSuccess(new Gson().fromJson(this.context.getSharedPreferences("nl.kruidvat.voordeelkaart.banners.prefs", 0).getString("KEY_DISMISSED_BANNERS", ""), (Type) List.class));
    }
}
