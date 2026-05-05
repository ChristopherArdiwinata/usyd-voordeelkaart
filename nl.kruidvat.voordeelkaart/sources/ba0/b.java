package ba0;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import com.adyen.threeds2.R;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: LocalStorage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0013\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001\u001fB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n0\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0016\u0010\u0010J\u0018\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001bH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R%\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R%\u0010(\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00170\t8\u0006¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010$R%\u0010-\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b,\u0010$¨\u0006."}, d2 = {"Lba0/b;", "", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "dataStore", "<init>", "(Landroidx/datastore/core/DataStore;)V", "", "componentId", "Li70/g;", "", "j", "(Ljava/lang/String;)Li70/g;", "groupType", "Ll30/j0;", "n", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "string", "o", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "store", "m", "", "canShow", "l", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "offers", "k", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/datastore/core/DataStore;", "b", "Li70/g;", "g", "()Li70/g;", "notificationGroupsState", "c", "h", "recentSearchTermsState", "d", "i", "showEnrollmentSignUp", "f", "favoriteStoresState", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f9894g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Gson f9895h = new Gson();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Preferences.Key<Set<String>> f9896i = PreferencesKeys.stringSetKey("key_notification_groups");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Preferences.Key<Set<String>> f9897j = PreferencesKeys.stringSetKey("key_recent_search_terms");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Preferences.Key<Boolean> f9898k = PreferencesKeys.booleanKey("key_show_enrollment_signup");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Preferences.Key<Set<String>> f9899l = PreferencesKeys.stringSetKey("key_recent_favorite_stores");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Preferences.Key<Set<String>> f9900m = PreferencesKeys.stringSetKey("key_last_viewed_products");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DataStore<Preferences> dataStore;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i70.g<Set<String>> notificationGroupsState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i70.g<Set<String>> recentSearchTermsState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.g<Boolean> showEnrollmentSignUp;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.g<Set<String>> favoriteStoresState;

    /* JADX INFO: renamed from: ba0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocalStorage.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.datasource.LocalStorage$deleteRecentSearchTerms$2", f = "LocalStorage.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "preferences", "Ll30/j0;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {2, 2, 0})
    static final class C0159b extends m implements p<MutablePreferences, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9907b;

        C0159b(Continuation<? super C0159b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super j0> continuation) {
            return ((C0159b) create(mutablePreferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            C0159b c0159b = new C0159b(continuation);
            c0159b.f9907b = obj;
            return c0159b;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.f9907b;
            q30.b.f();
            if (this.f9906a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            mutablePreferences.remove(b.f9897j);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LocalStorage.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.datasource.LocalStorage$favoriteStoresState$1", f = "LocalStorage.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "it", "Landroidx/datastore/preferences/core/Preferences;"}, k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends m implements p<Preferences, Continuation<? super Set<? extends String>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9909b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(continuation);
            cVar.f9909b = obj;
            return cVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Preferences preferences, Continuation<? super Set<String>> continuation) {
            return ((c) create(preferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Preferences preferences = (Preferences) this.f9909b;
            q30.b.f();
            if (this.f9908a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return preferences.get(b.f9899l);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(Preferences preferences, Continuation<? super Set<? extends String>> continuation) {
            return invoke2(preferences, (Continuation<? super Set<String>>) continuation);
        }
    }

    /* JADX INFO: compiled from: LocalStorage.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.datasource.LocalStorage$getUserPersonalOfferIds$1", f = "LocalStorage.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "it", "Landroidx/datastore/preferences/core/Preferences;"}, k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends m implements p<Preferences, Continuation<? super Set<? extends String>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Preferences.Key<Set<String>> f9912c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Preferences.Key<Set<String>> key, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f9912c = key;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f9912c, continuation);
            dVar.f9911b = obj;
            return dVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Preferences preferences, Continuation<? super Set<String>> continuation) {
            return ((d) create(preferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Preferences preferences = (Preferences) this.f9911b;
            q30.b.f();
            if (this.f9910a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Set set = (Set) preferences.get(this.f9912c);
            return set == null ? a1.d() : set;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(Preferences preferences, Continuation<? super Set<? extends String>> continuation) {
            return invoke2(preferences, (Continuation<? super Set<String>>) continuation);
        }
    }

    /* JADX INFO: compiled from: LocalStorage.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.datasource.LocalStorage$notificationGroupsState$1", f = "LocalStorage.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "it", "Landroidx/datastore/preferences/core/Preferences;"}, k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends m implements p<Preferences, Continuation<? super Set<? extends String>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9914b;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(continuation);
            eVar.f9914b = obj;
            return eVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Preferences preferences, Continuation<? super Set<String>> continuation) {
            return ((e) create(preferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Preferences preferences = (Preferences) this.f9914b;
            q30.b.f();
            if (this.f9913a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return preferences.get(b.f9896i);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(Preferences preferences, Continuation<? super Set<? extends String>> continuation) {
            return invoke2(preferences, (Continuation<? super Set<String>>) continuation);
        }
    }

    /* JADX INFO: compiled from: LocalStorage.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.datasource.LocalStorage$recentSearchTermsState$1", f = "LocalStorage.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "it", "Landroidx/datastore/preferences/core/Preferences;"}, k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends m implements p<Preferences, Continuation<? super Set<? extends String>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9916b;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(continuation);
            fVar.f9916b = obj;
            return fVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Preferences preferences, Continuation<? super Set<String>> continuation) {
            return ((f) create(preferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Preferences preferences = (Preferences) this.f9916b;
            q30.b.f();
            if (this.f9915a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return preferences.get(b.f9897j);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(Preferences preferences, Continuation<? super Set<? extends String>> continuation) {
            return invoke2(preferences, (Continuation<? super Set<String>>) continuation);
        }
    }

    /* JADX INFO: compiled from: LocalStorage.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.datasource.LocalStorage$saveUserPersonalOffersId$2", f = "LocalStorage.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "it", "Ll30/j0;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends m implements p<MutablePreferences, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Preferences.Key<Set<String>> f9919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List<String> f9920d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Preferences.Key<Set<String>> key, List<String> list, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f9919c = key;
            this.f9920d = list;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super j0> continuation) {
            return ((g) create(mutablePreferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f9919c, this.f9920d, continuation);
            gVar.f9918b = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.f9918b;
            q30.b.f();
            if (this.f9917a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            mutablePreferences.set(this.f9919c, u.p1(this.f9920d));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LocalStorage.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.datasource.LocalStorage$setEnrollmentSignup$2", f = "LocalStorage.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "it", "Ll30/j0;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends m implements p<MutablePreferences, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f9923c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(boolean z11, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f9923c = z11;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super j0> continuation) {
            return ((h) create(mutablePreferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f9923c, continuation);
            hVar.f9922b = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.f9922b;
            q30.b.f();
            if (this.f9921a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            mutablePreferences.set(b.f9898k, kotlin.coroutines.jvm.internal.b.a(this.f9923c));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LocalStorage.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.datasource.LocalStorage$showEnrollmentSignUp$1", f = "LocalStorage.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/Preferences;"}, k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i extends m implements p<Preferences, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9925b;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(continuation);
            iVar.f9925b = obj;
            return iVar;
        }

        @Override // z30.p
        public final Object invoke(Preferences preferences, Continuation<? super Boolean> continuation) {
            return ((i) create(preferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Preferences preferences = (Preferences) this.f9925b;
            q30.b.f();
            if (this.f9924a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Boolean bool = (Boolean) preferences.get(b.f9898k);
            return kotlin.coroutines.jvm.internal.b.a(bool != null ? bool.booleanValue() : true);
        }
    }

    /* JADX INFO: compiled from: LocalStorage.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.datasource.LocalStorage$toggleFavoriteStore$2", f = "LocalStorage.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "preferences", "Ll30/j0;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {2, 2, 0})
    static final class j extends m implements p<MutablePreferences, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9927b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f9928c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(String str, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f9928c = str;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super j0> continuation) {
            return ((j) create(mutablePreferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.f9928c, continuation);
            jVar.f9927b = obj;
            return jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Set linkedHashSet;
            MutablePreferences mutablePreferences = (MutablePreferences) this.f9927b;
            q30.b.f();
            if (this.f9926a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Set set = (Set) mutablePreferences.get(b.f9899l);
            if (set == null || (linkedHashSet = u.o1(set)) == null) {
                linkedHashSet = new LinkedHashSet();
            }
            if (!linkedHashSet.remove(this.f9928c)) {
                linkedHashSet.add(this.f9928c);
            }
            mutablePreferences.set(b.f9899l, linkedHashSet);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LocalStorage.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.datasource.LocalStorage$toggleNotificationsGroup$2", f = "LocalStorage.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "preferences", "Ll30/j0;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {2, 2, 0})
    static final class k extends m implements p<MutablePreferences, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f9931c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f9931c = str;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super j0> continuation) {
            return ((k) create(mutablePreferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            k kVar = new k(this.f9931c, continuation);
            kVar.f9930b = obj;
            return kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Set linkedHashSet;
            MutablePreferences mutablePreferences = (MutablePreferences) this.f9930b;
            q30.b.f();
            if (this.f9929a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Set set = (Set) mutablePreferences.get(b.f9896i);
            if (set == null || (linkedHashSet = u.o1(set)) == null) {
                linkedHashSet = new LinkedHashSet();
            }
            if (!linkedHashSet.remove(this.f9931c)) {
                linkedHashSet.add(this.f9931c);
            }
            mutablePreferences.set(b.f9896i, linkedHashSet);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LocalStorage.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.datasource.LocalStorage$updateRecentSearchTerms$2", f = "LocalStorage.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "preferences", "Ll30/j0;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {2, 2, 0})
    static final class l extends m implements p<MutablePreferences, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f9934c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(String str, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f9934c = str;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super j0> continuation) {
            return ((l) create(mutablePreferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            l lVar = new l(this.f9934c, continuation);
            lVar.f9933b = obj;
            return lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List arrayList;
            MutablePreferences mutablePreferences = (MutablePreferences) this.f9933b;
            q30.b.f();
            if (this.f9932a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Set set = (Set) mutablePreferences.get(b.f9897j);
            if (set == null || (arrayList = u.n1(set)) == null) {
                arrayList = new ArrayList();
            }
            if (arrayList.isEmpty()) {
                kotlin.coroutines.jvm.internal.b.a(arrayList.add(this.f9934c));
            } else {
                int iIndexOf = arrayList.indexOf(this.f9934c);
                if (iIndexOf == 0) {
                    return j0.f45804a;
                }
                if (iIndexOf != -1) {
                    arrayList.remove(iIndexOf);
                } else if (arrayList.size() == 5) {
                    arrayList.remove(arrayList.size() - 1);
                }
                arrayList.add(0, this.f9934c);
            }
            mutablePreferences.set(b.f9897j, u.p1(arrayList));
            return j0.f45804a;
        }
    }

    public b(DataStore<Preferences> dataStore) {
        s.i(dataStore, "dataStore");
        this.dataStore = dataStore;
        this.notificationGroupsState = i70.i.L(dataStore.getData(), new e(null));
        this.recentSearchTermsState = i70.i.L(dataStore.getData(), new f(null));
        this.showEnrollmentSignUp = i70.i.L(dataStore.getData(), new i(null));
        this.favoriteStoresState = i70.i.L(dataStore.getData(), new c(null));
    }

    public final Object e(Continuation<? super j0> continuation) {
        Object objEdit = PreferencesKt.edit(this.dataStore, new C0159b(null), continuation);
        return objEdit == q30.b.f() ? objEdit : j0.f45804a;
    }

    public final i70.g<Set<String>> f() {
        return this.favoriteStoresState;
    }

    public final i70.g<Set<String>> g() {
        return this.notificationGroupsState;
    }

    public final i70.g<Set<String>> h() {
        return this.recentSearchTermsState;
    }

    public final i70.g<Boolean> i() {
        return this.showEnrollmentSignUp;
    }

    public final i70.g<Set<String>> j(String componentId) {
        s.i(componentId, "componentId");
        return i70.i.L(this.dataStore.getData(), new d(PreferencesKeys.stringSetKey("key_last_viewed_products_" + componentId), null));
    }

    public final Object k(String str, List<String> list, Continuation<? super j0> continuation) {
        Object objEdit = PreferencesKt.edit(this.dataStore, new g(PreferencesKeys.stringSetKey("key_last_viewed_products_" + str), list, null), continuation);
        return objEdit == q30.b.f() ? objEdit : j0.f45804a;
    }

    public final Object l(boolean z11, Continuation<? super j0> continuation) {
        Object objEdit = PreferencesKt.edit(this.dataStore, new h(z11, null), continuation);
        return objEdit == q30.b.f() ? objEdit : j0.f45804a;
    }

    public final Object m(String str, Continuation<? super j0> continuation) {
        Object objEdit = PreferencesKt.edit(this.dataStore, new j(str, null), continuation);
        return objEdit == q30.b.f() ? objEdit : j0.f45804a;
    }

    public final Object n(String str, Continuation<? super j0> continuation) {
        Object objEdit = PreferencesKt.edit(this.dataStore, new k(str, null), continuation);
        return objEdit == q30.b.f() ? objEdit : j0.f45804a;
    }

    public final Object o(String str, Continuation<? super j0> continuation) {
        if (r.q0(str)) {
            return j0.f45804a;
        }
        Object objEdit = PreferencesKt.edit(this.dataStore, new l(str, null), continuation);
        return objEdit == q30.b.f() ? objEdit : j0.f45804a;
    }
}
