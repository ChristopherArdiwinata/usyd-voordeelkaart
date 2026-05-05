package nl.kruidvat.customer.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FavoriteManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lnl/kruidvat/customer/utils/s;", "", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: nl.kruidvat.customer.utils.s$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FavoriteManager.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lnl/kruidvat/customer/utils/s$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "b", "(Landroid/content/Context;)Ljava/util/List;", "store", "", "a", "(Landroid/content/Context;Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;)Z", "", "FAVORITE", "Ljava/lang/String;", "PREFS_FILENAME", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: nl.kruidvat.customer.utils.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FavoriteManager.kt */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"nl/kruidvat/customer/utils/s$a$a", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0861a extends TypeToken<List<? extends StoreStock>> {
            C0861a() {
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Context context, StoreStock store) {
            Object next;
            kotlin.jvm.internal.s.i(store, "store");
            Iterator<T> it = b(context).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.s.e(((StoreStock) next).getName(), store.getName())) {
                    break;
                }
            }
            return ((StoreStock) next) != null;
        }

        public final List<StoreStock> b(Context context) {
            SharedPreferences sharedPreferences = context != null ? context.getSharedPreferences("nl.kruidvat.voordeelkaart.favorites.prefs", 0) : null;
            if (sharedPreferences == null || !sharedPreferences.contains("favorite_key")) {
                return kotlin.collections.u.n();
            }
            Object objFromJson = new Gson().fromJson(sharedPreferences.getString("favorite_key", "[]"), new C0861a().getType());
            kotlin.jvm.internal.s.f(objFromJson);
            return (List) objFromJson;
        }

        private Companion() {
        }
    }
}
