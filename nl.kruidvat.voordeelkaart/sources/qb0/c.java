package qb0;

import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import com.adyen.threeds2.R;
import i70.g;
import i70.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import nl.kruidvat.customer.app.core.KVApp;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: LastViewedProductsPreferences.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0007\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\u000eB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R+\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00150\u00148\u0006¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u001c"}, d2 = {"Lqb0/c;", "", "Landroid/content/Context;", "context", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "dataStore", "<init>", "(Landroid/content/Context;Landroidx/datastore/core/DataStore;)V", "", "productCode", "Ll30/j0;", "d", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/datastore/core/DataStore;", "", "b", "I", "maxProductsCount", "Li70/g;", "", "c", "Li70/g;", "()Li70/g;", "getLastViewedProducts$annotations", "()V", "lastViewedProducts", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f62687e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Preferences.Key<String> f62688f = PreferencesKeys.stringKey("key_last_viewed_products");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DataStore<Preferences> dataStore;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int maxProductsCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final g<List<String>> lastViewedProducts;

    /* JADX INFO: compiled from: LastViewedProductsPreferences.kt */
    @f(c = "nl.kruidvat.customer.app.ui.cart.utils.LastViewedProductsPreferences$lastViewedProducts$1", f = "LastViewedProductsPreferences.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "it", "Landroidx/datastore/preferences/core/Preferences;"}, k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends m implements p<Preferences, Continuation<? super List<? extends String>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f62693b;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(continuation);
            bVar.f62693b = obj;
            return bVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Preferences preferences, Continuation<? super List<String>> continuation) {
            return ((b) create(preferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List listP0;
            Preferences preferences = (Preferences) this.f62693b;
            q30.b.f();
            if (this.f62692a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            String str = (String) preferences.get(c.f62688f);
            if (str == null || (listP0 = r.P0(str, new String[]{"|"}, false, 0, 6, null)) == null) {
                return null;
            }
            return u.b1(listP0, 10);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(Preferences preferences, Continuation<? super List<? extends String>> continuation) {
            return invoke2(preferences, (Continuation<? super List<String>>) continuation);
        }
    }

    /* JADX INFO: renamed from: qb0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LastViewedProductsPreferences.kt */
    @f(c = "nl.kruidvat.customer.app.ui.cart.utils.LastViewedProductsPreferences$updateLastViewedProducts$2", f = "LastViewedProductsPreferences.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "preferences", "Ll30/j0;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {2, 2, 0})
    static final class C0974c extends m implements p<MutablePreferences, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f62695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f62696c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f62697d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0974c(String str, c cVar, Continuation<? super C0974c> continuation) {
            super(2, continuation);
            this.f62696c = str;
            this.f62697d = cVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super j0> continuation) {
            return ((C0974c) create(mutablePreferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            C0974c c0974c = new C0974c(this.f62696c, this.f62697d, continuation);
            c0974c.f62695b = obj;
            return c0974c;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List listN;
            MutablePreferences mutablePreferences = (MutablePreferences) this.f62695b;
            q30.b.f();
            if (this.f62694a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            String str = (String) mutablePreferences.get(c.f62688f);
            if (str == null || (listN = r.P0(str, new String[]{"|"}, false, 0, 6, null)) == null) {
                listN = u.n();
            }
            kotlin.collections.m mVar = new kotlin.collections.m(listN);
            if (mVar.contains(this.f62696c)) {
                mVar.remove(this.f62696c);
            }
            mVar.addFirst(this.f62696c);
            mutablePreferences.set(c.f62688f, u.C0(u.b1(mVar, this.f62697d.maxProductsCount + 1), "|", null, null, 0, null, null, 62, null));
            return j0.f45804a;
        }
    }

    public c(Context context, DataStore<Preferences> dataStore) {
        s.i(context, "context");
        s.i(dataStore, "dataStore");
        this.dataStore = dataStore;
        Double d11 = (Double) KVApp.INSTANCE.a(context, aa0.a.PDPLastViewedProductsMaxNumber);
        this.maxProductsCount = d11 != null ? (int) d11.doubleValue() : 10;
        this.lastViewedProducts = i.L(dataStore.getData(), new b(null));
    }

    public final g<List<String>> c() {
        return this.lastViewedProducts;
    }

    public final Object d(String str, Continuation<? super j0> continuation) {
        if (str == null || r.q0(str)) {
            return j0.f45804a;
        }
        Object objEdit = PreferencesKt.edit(this.dataStore, new C0974c(str, this, null), continuation);
        return objEdit == q30.b.f() ? objEdit : j0.f45804a;
    }
}
