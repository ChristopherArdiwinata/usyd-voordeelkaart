package ie0;

import android.content.Context;
import android.content.SharedPreferences;
import com.adyen.threeds2.R;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import uc0.MyKVStateSuccess;

/* JADX INFO: compiled from: StoreDismissedBannersUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \r2\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001:\u0002\r\nB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\t\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\u000e"}, d2 = {"Lie0/o0;", "Lie0/c;", "Luc0/e;", "", "Lie0/o0$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "params", "a", "(Lie0/o0$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o0 extends c<uc0.e<? extends Boolean>, Params> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38291c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: ie0.o0$b, reason: from toString */
    /* JADX INFO: compiled from: StoreDismissedBannersUseCase.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, d2 = {"Lie0/o0$b;", "", "", "uid", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Params {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String uid;

        public Params(String uid) {
            kotlin.jvm.internal.s.i(uid, "uid");
            this.uid = uid;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Params) && kotlin.jvm.internal.s.e(this.uid, ((Params) other).uid);
        }

        public int hashCode() {
            return this.uid.hashCode();
        }

        public String toString() {
            return "Params(uid=" + this.uid + ")";
        }
    }

    public o0(Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        this.context = context;
    }

    public Object a(Params params, Continuation<? super uc0.e<Boolean>> continuation) {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("nl.kruidvat.voordeelkaart.banners.prefs", 0);
        Object objFromJson = new Gson().fromJson(sharedPreferences.getString("KEY_DISMISSED_BANNERS", "[]"), (Type) List.class);
        kotlin.jvm.internal.s.h(objFromJson, "fromJson(...)");
        List listN1 = kotlin.collections.u.n1((Collection) objFromJson);
        listN1.add(params.getUid());
        return new MyKVStateSuccess(kotlin.coroutines.jvm.internal.b.a(sharedPreferences.edit().putString("KEY_DISMISSED_BANNERS", new Gson().toJson(listN1)).commit()));
    }
}
