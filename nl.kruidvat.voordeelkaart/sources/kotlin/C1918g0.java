package kotlin;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import g40.l;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import l30.v;
import l30.z;
import q30.b;
import z30.p;

/* JADX INFO: renamed from: f8.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GlanceAppWidgetManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002!%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u0010\u0010\u000fJ4\u0010\u0018\u001a\u00020\u0017\"\b\b\u0000\u0010\u0012*\u00020\u0011\"\b\b\u0001\u0010\u0014*\u00020\u00132\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0001H\u0080@¢\u0006\u0004\b\u0018\u0010\u0019J.\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c\"\b\b\u0000\u0010\u001a*\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0017H\u0080@¢\u0006\u0004\b \u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010'\u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R!\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\t¨\u0006-"}, d2 = {"Lf8/g0;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "k", "()Landroidx/datastore/core/DataStore;", "prefs", "Lf8/g0$b;", "h", "(Landroidx/datastore/preferences/core/Preferences;)Lf8/g0$b;", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "Lf8/i0;", "R", "Lf8/e0;", i.f21752m, "receiver", "provider", "Ll30/j0;", "m", "(Lf8/i0;Lf8/e0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Ljava/lang/Class;", "", "Ld8/s;", "j", "(Ljava/lang/Class;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "a", "Landroid/content/Context;", "Landroid/appwidget/AppWidgetManager;", "kotlin.jvm.PlatformType", "b", "Landroid/appwidget/AppWidgetManager;", "appWidgetManager", "c", "Ll30/m;", "i", "dataStore", "d", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1918g0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static DataStore<Preferences> f27721g;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AppWidgetManager appWidgetManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m dataStore = n.b(new e());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f27718d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f27719e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c40.c<Context, DataStore<Preferences>> f27720f = PreferenceDataStoreDelegateKt.preferencesDataStore$default("GlanceAppWidgetManager", null, null, null, 14, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Preferences.Key<Set<String>> f27722h = PreferencesKeys.stringSetKey("list::Providers");

    /* JADX INFO: renamed from: f8.g0$a */
    /* JADX INFO: compiled from: GlanceAppWidgetManager.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\u0004*\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\u0004*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u0004\u0018\u00010\t*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013*\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001c0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lf8/g0$a;", "", "<init>", "()V", "", "provider", "Landroidx/datastore/preferences/core/Preferences$Key;", "j", "(Ljava/lang/String;)Landroidx/datastore/preferences/core/Preferences$Key;", "Lf8/i0;", "g", "(Lf8/i0;)Ljava/lang/String;", "Lf8/e0;", "f", "(Lf8/e0;)Ljava/lang/String;", "Landroid/appwidget/AppWidgetProviderInfo;", "i", "(Landroid/appwidget/AppWidgetProviderInfo;)Lf8/i0;", "Landroid/content/Context;", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "appManagerDataStore$delegate", "Lc40/c;", "h", "(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", "appManagerDataStore", "dataStoreSingleton", "Landroidx/datastore/core/DataStore;", "", "providersKey", "Landroidx/datastore/preferences/core/Preferences$Key;", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ l<Object>[] f27726a = {o0.i(new h0(a.class, "appManagerDataStore", "getAppManagerDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String f(AbstractC1912e0 abstractC1912e0) {
            String canonicalName = abstractC1912e0.getClass().getCanonicalName();
            if (canonicalName != null) {
                return canonicalName;
            }
            throw new IllegalArgumentException("no provider name");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String g(AbstractC1924i0 abstractC1924i0) {
            String canonicalName = abstractC1924i0.getClass().getCanonicalName();
            if (canonicalName != null) {
                return canonicalName;
            }
            throw new IllegalArgumentException("no receiver name");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final DataStore<Preferences> h(Context context) {
            return (DataStore) C1918g0.f27720f.getValue(context, f27726a[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final AbstractC1924i0 i(AppWidgetProviderInfo appWidgetProviderInfo) throws IllegalAccessException, InstantiationException, InvocationTargetException {
            Object objNewInstance = Class.forName(appWidgetProviderInfo.provider.getClassName()).getDeclaredConstructor(null).newInstance(null);
            if (objNewInstance instanceof AbstractC1924i0) {
                return (AbstractC1924i0) objNewInstance;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Preferences.Key<String> j(String provider) {
            return PreferencesKeys.stringKey("provider:" + provider);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: f8.g0$b, reason: from toString */
    /* JADX INFO: compiled from: GlanceAppWidgetManager.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B9\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0002¢\u0006\u0004\b\b\u0010\tB\u001d\b\u0016\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\b\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R)\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017¨\u0006\u0019"}, d2 = {"Lf8/g0$b;", "", "", "Landroid/content/ComponentName;", "", "receiverToProviderName", "", "providerNameToReceivers", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "(Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "getReceiverToProviderName", "()Ljava/util/Map;", "b", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final /* data */ class State {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Map<ComponentName, String> receiverToProviderName;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final Map<String, List<ComponentName>> providerNameToReceivers;

        /* JADX WARN: Multi-variable type inference failed */
        public State() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public final Map<String, List<ComponentName>> a() {
            return this.providerNameToReceivers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return s.e(this.receiverToProviderName, state.receiverToProviderName) && s.e(this.providerNameToReceivers, state.providerNameToReceivers);
        }

        public int hashCode() {
            return (this.receiverToProviderName.hashCode() * 31) + this.providerNameToReceivers.hashCode();
        }

        public String toString() {
            return "State(receiverToProviderName=" + this.receiverToProviderName + ", providerNameToReceivers=" + this.providerNameToReceivers + ')';
        }

        /* JADX WARN: Multi-variable type inference failed */
        public State(Map<ComponentName, String> map, Map<String, ? extends List<ComponentName>> map2) {
            this.receiverToProviderName = map;
            this.providerNameToReceivers = map2;
        }

        public /* synthetic */ State(Map map, Map map2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? r0.i() : map, (i11 & 2) != 0 ? r0.i() : map2);
        }

        public State(Map<ComponentName, String> map) {
            this(map, C1921h0.b(map));
        }
    }

    /* JADX INFO: renamed from: f8.g0$c */
    /* JADX INFO: compiled from: GlanceAppWidgetManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.appwidget.GlanceAppWidgetManager$addAllReceiversAndProvidersToPreferences$2", f = "GlanceAppWidgetManager.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Landroidx/datastore/preferences/core/Preferences;", "prefs"}, k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<Preferences, Continuation<? super Preferences>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f27730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<AbstractC1924i0> f27731c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(List<? extends AbstractC1924i0> list, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f27731c = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f27731c, continuation);
            cVar.f27730b = obj;
            return cVar;
        }

        @Override // z30.p
        public final Object invoke(Preferences preferences, Continuation<? super Preferences> continuation) {
            return ((c) create(preferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f27729a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            MutablePreferences mutablePreferences = ((Preferences) this.f27730b).toMutablePreferences();
            List<AbstractC1924i0> list = this.f27731c;
            Preferences.Key key = C1918g0.f27722h;
            ArrayList arrayList = new ArrayList(u.y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC1924i0) it.next()).getClass().getName());
            }
            mutablePreferences.set(key, u.p1(arrayList));
            for (AbstractC1924i0 abstractC1924i0 : list) {
                mutablePreferences.set(C1918g0.f27718d.j(C1918g0.f27718d.g(abstractC1924i0)), C1918g0.f27718d.f(abstractC1924i0.getGlanceAppWidget()));
            }
            return mutablePreferences.toPreferences();
        }
    }

    /* JADX INFO: renamed from: f8.g0$d */
    /* JADX INFO: compiled from: GlanceAppWidgetManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.appwidget.GlanceAppWidgetManager$cleanReceivers$2", f = "GlanceAppWidgetManager.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Landroidx/datastore/preferences/core/Preferences;", "prefs"}, k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.m implements p<Preferences, Continuation<? super Preferences>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f27733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Set<String> f27734c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Set<String> set, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f27734c = set;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f27734c, continuation);
            dVar.f27733b = obj;
            return dVar;
        }

        @Override // z30.p
        public final Object invoke(Preferences preferences, Continuation<? super Preferences> continuation) {
            return ((d) create(preferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f27732a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Preferences preferences = (Preferences) this.f27733b;
            Set set = (Set) preferences.get(C1918g0.f27722h);
            if (set != null) {
                Set<String> set2 = this.f27734c;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : set) {
                    if (!set2.contains((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    MutablePreferences mutablePreferences = preferences.toMutablePreferences();
                    mutablePreferences.set(C1918g0.f27722h, a1.j(set, arrayList));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        mutablePreferences.remove(C1918g0.f27718d.j((String) it.next()));
                    }
                    return mutablePreferences.toPreferences();
                }
            }
            return preferences;
        }
    }

    /* JADX INFO: renamed from: f8.g0$e */
    /* JADX INFO: compiled from: GlanceAppWidgetManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "a", "()Landroidx/datastore/core/DataStore;"}, k = 3, mv = {1, 8, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.a<DataStore<Preferences>> {
        e() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DataStore<Preferences> invoke() {
            return C1918g0.this.k();
        }
    }

    /* JADX INFO: renamed from: f8.g0$f */
    /* JADX INFO: compiled from: GlanceAppWidgetManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.appwidget.GlanceAppWidgetManager", f = "GlanceAppWidgetManager.kt", l = {R.styleable.AppCompatTheme_windowActionBar}, m = "getGlanceIds")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f<T extends AbstractC1912e0> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f27736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f27737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f27738c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f27740e;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f27738c = obj;
            this.f27740e |= Integer.MIN_VALUE;
            return C1918g0.this.j(null, this);
        }
    }

    /* JADX INFO: renamed from: f8.g0$g */
    /* JADX INFO: compiled from: GlanceAppWidgetManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.appwidget.GlanceAppWidgetManager", f = "GlanceAppWidgetManager.kt", l = {108, 109}, m = "getState")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f27741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f27742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f27743c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f27745e;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f27743c = obj;
            this.f27745e |= Integer.MIN_VALUE;
            return C1918g0.this.l(this);
        }
    }

    /* JADX INFO: renamed from: f8.g0$h */
    /* JADX INFO: compiled from: GlanceAppWidgetManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.appwidget.GlanceAppWidgetManager$updateReceiver$2", f = "GlanceAppWidgetManager.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lf8/i0;", "R", "Lf8/e0;", i.f21752m, "Landroidx/datastore/preferences/core/Preferences;", "pref", "<anonymous>", "(Landroidx/datastore/preferences/core/Preferences;)Landroidx/datastore/preferences/core/Preferences;"}, k = 3, mv = {1, 8, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements p<Preferences, Continuation<? super Preferences>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f27747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f27748c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f27749d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(String str, String str2, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f27748c = str;
            this.f27749d = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f27748c, this.f27749d, continuation);
            hVar.f27747b = obj;
            return hVar;
        }

        @Override // z30.p
        public final Object invoke(Preferences preferences, Continuation<? super Preferences> continuation) {
            return ((h) create(preferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f27746a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Preferences preferences = (Preferences) this.f27747b;
            MutablePreferences mutablePreferences = preferences.toMutablePreferences();
            String str = this.f27748c;
            String str2 = this.f27749d;
            Preferences.Key key = C1918g0.f27722h;
            Set setD = (Set) preferences.get(C1918g0.f27722h);
            if (setD == null) {
                setD = a1.d();
            }
            mutablePreferences.set(key, a1.m(setD, str));
            mutablePreferences.set(C1918g0.f27718d.j(str), str2);
            return mutablePreferences.toPreferences();
        }
    }

    public C1918g0(Context context) {
        this.context = context;
        this.appWidgetManager = AppWidgetManager.getInstance(context);
    }

    private final Object f(Continuation<? super Preferences> continuation) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        List<AppWidgetProviderInfo> installedProviders = this.appWidgetManager.getInstalledProviders();
        ArrayList arrayList = new ArrayList();
        for (Object obj : installedProviders) {
            if (s.e(((AppWidgetProviderInfo) obj).provider.getPackageName(), this.context.getPackageName())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC1924i0 abstractC1924i0I = f27718d.i((AppWidgetProviderInfo) it.next());
            if (abstractC1924i0I != null) {
                arrayList2.add(abstractC1924i0I);
            }
        }
        return i().updateData(new c(arrayList2, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final State h(Preferences prefs) {
        String packageName = this.context.getPackageName();
        Set<String> set = (Set) prefs.get(f27722h);
        Map map = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (set == null) {
            return new State(map, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : set) {
            ComponentName componentName = new ComponentName(packageName, str);
            String str2 = (String) prefs.get(f27718d.j(str));
            l30.s sVarA = str2 == null ? null : z.a(componentName, str2);
            if (sVarA != null) {
                arrayList.add(sVarA);
            }
        }
        return new State(r0.s(arrayList));
    }

    private final DataStore<Preferences> i() {
        return (DataStore) this.dataStore.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DataStore<Preferences> k() {
        DataStore<Preferences> dataStoreH;
        a aVar = f27718d;
        synchronized (aVar) {
            dataStoreH = f27721g;
            if (dataStoreH == null) {
                dataStoreH = aVar.h(this.context);
                f27721g = dataStoreH;
            }
        }
        return dataStoreH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(kotlin.coroutines.Continuation<? super kotlin.C1918g0.State> r8) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
        /*
            r7 = this;
            boolean r0 = r8 instanceof kotlin.C1918g0.g
            if (r0 == 0) goto L13
            r0 = r8
            f8.g0$g r0 = (kotlin.C1918g0.g) r0
            int r1 = r0.f27745e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27745e = r1
            goto L18
        L13:
            f8.g0$g r0 = new f8.g0$g
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f27743c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f27745e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r0 = r0.f27741a
            f8.g0 r0 = (kotlin.C1918g0) r0
            l30.v.b(r8)
            goto L7e
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L38:
            java.lang.Object r2 = r0.f27742b
            f8.g0 r2 = (kotlin.C1918g0) r2
            java.lang.Object r4 = r0.f27741a
            f8.g0 r4 = (kotlin.C1918g0) r4
            l30.v.b(r8)
            goto L5e
        L44:
            l30.v.b(r8)
            androidx.datastore.core.DataStore r8 = r7.i()
            i70.g r8 = r8.getData()
            r0.f27741a = r7
            r0.f27742b = r7
            r0.f27745e = r4
            java.lang.Object r8 = i70.i.B(r8, r0)
            if (r8 != r1) goto L5c
            goto L7c
        L5c:
            r2 = r7
            r4 = r2
        L5e:
            r5 = r8
            androidx.datastore.preferences.core.Preferences r5 = (androidx.datastore.preferences.core.Preferences) r5
            androidx.datastore.preferences.core.Preferences$Key<java.util.Set<java.lang.String>> r6 = kotlin.C1918g0.f27722h
            java.lang.Object r5 = r5.get(r6)
            r6 = 0
            if (r5 == 0) goto L6b
            goto L6c
        L6b:
            r8 = r6
        L6c:
            androidx.datastore.preferences.core.Preferences r8 = (androidx.datastore.preferences.core.Preferences) r8
            if (r8 != 0) goto L81
            r0.f27741a = r2
            r0.f27742b = r6
            r0.f27745e = r3
            java.lang.Object r8 = r4.f(r0)
            if (r8 != r1) goto L7d
        L7c:
            return r1
        L7d:
            r0 = r2
        L7e:
            androidx.datastore.preferences.core.Preferences r8 = (androidx.datastore.preferences.core.Preferences) r8
            r2 = r0
        L81:
            f8.g0$b r8 = r2.h(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1918g0.l(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object g(Continuation<? super j0> continuation) {
        String packageName = this.context.getPackageName();
        List<AppWidgetProviderInfo> installedProviders = this.appWidgetManager.getInstalledProviders();
        ArrayList arrayList = new ArrayList();
        for (Object obj : installedProviders) {
            if (s.e(((AppWidgetProviderInfo) obj).provider.getPackageName(), packageName)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(u.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((AppWidgetProviderInfo) it.next()).provider.getClassName());
        }
        Object objUpdateData = i().updateData(new d(u.p1(arrayList2), null), continuation);
        return objUpdateData == b.f() ? objUpdateData : j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends kotlin.AbstractC1912e0> java.lang.Object j(java.lang.Class<T> r8, kotlin.coroutines.Continuation<? super java.util.List<? extends d8.s>> r9) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
        /*
            r7 = this;
            boolean r0 = r9 instanceof kotlin.C1918g0.f
            if (r0 == 0) goto L13
            r0 = r9
            f8.g0$f r0 = (kotlin.C1918g0.f) r0
            int r1 = r0.f27740e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27740e = r1
            goto L18
        L13:
            f8.g0$f r0 = new f8.g0$f
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f27738c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f27740e
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r8 = r0.f27737b
            java.lang.Class r8 = (java.lang.Class) r8
            java.lang.Object r0 = r0.f27736a
            f8.g0 r0 = (kotlin.C1918g0) r0
            l30.v.b(r9)
            goto L4a
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            l30.v.b(r9)
            r0.f27736a = r7
            r0.f27737b = r8
            r0.f27740e = r3
            java.lang.Object r9 = r7.l(r0)
            if (r9 != r1) goto L49
            return r1
        L49:
            r0 = r7
        L4a:
            f8.g0$b r9 = (kotlin.C1918g0.State) r9
            java.lang.String r8 = r8.getCanonicalName()
            if (r8 == 0) goto L9a
            java.util.Map r9 = r9.a()
            java.lang.Object r8 = r9.get(r8)
            java.util.List r8 = (java.util.List) r8
            if (r8 != 0) goto L63
            java.util.List r8 = kotlin.collections.u.n()
            return r8
        L63:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r8 = r8.iterator()
        L6c:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L99
            java.lang.Object r1 = r8.next()
            android.content.ComponentName r1 = (android.content.ComponentName) r1
            android.appwidget.AppWidgetManager r2 = r0.appWidgetManager
            int[] r1 = r2.getAppWidgetIds(r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1.length
            r2.<init>(r3)
            int r3 = r1.length
            r4 = 0
        L86:
            if (r4 >= r3) goto L95
            r5 = r1[r4]
            f8.c r6 = new f8.c
            r6.<init>(r5)
            r2.add(r6)
            int r4 = r4 + 1
            goto L86
        L95:
            kotlin.collections.u.D(r9, r2)
            goto L6c
        L99:
            return r9
        L9a:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "no canonical provider name"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1918g0.j(java.lang.Class, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R extends AbstractC1924i0, P extends AbstractC1912e0> Object m(R r11, P p11, Continuation<? super j0> continuation) {
        a aVar = f27718d;
        Object objUpdateData = i().updateData(new h(aVar.g(r11), aVar.f(p11), null), continuation);
        return objUpdateData == b.f() ? objUpdateData : j0.f45804a;
    }
}
