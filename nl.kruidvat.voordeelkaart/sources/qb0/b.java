package qb0;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.ovolab.asw.consumer2.network.model.product.Product;
import f70.b2;
import f70.e1;
import f70.k;
import f70.o0;
import f70.p0;
import f70.w2;
import i70.i;
import ib0.KVOfflineOrderEntryUiModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.v;
import z30.p;

/* JADX INFO: compiled from: CartSharedPreferences.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000  2\u00020\u0001:\u0001\"B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u0013¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0016¢\u0006\u0004\b \u0010!R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R#\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140)0(8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R#\u00105\u001a\n 0*\u0004\u0018\u00010/0/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u00108\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00107¨\u00069"}, d2 = {"Lqb0/b;", "", "Landroid/content/Context;", "context", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "dataStore", "<init>", "(Landroid/content/Context;Landroidx/datastore/core/DataStore;)V", "", "text", "Lf70/b2;", "n", "(Ljava/lang/String;)Lf70/b2;", "j", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "e", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Lf70/b2;", "", "Lib0/i;", "offlineEntries", "Ll30/j0;", "l", "(Ljava/util/List;)V", "id", "", "isSelected", "m", "(Ljava/lang/String;Z)V", "h", "()Ljava/util/List;", "f", "()V", "a", "Landroidx/datastore/core/DataStore;", "Lf70/o0;", "b", "Lf70/o0;", "coroutineScope", "Li70/g;", "", "c", "Li70/g;", "g", "()Li70/g;", "notesState", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "d", "Ll30/m;", "i", "()Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "gson", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f62642g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Preferences.Key<String> f62643h = PreferencesKeys.stringKey("key_notes");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DataStore<Preferences> dataStore;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i70.g<List<KVOfflineOrderEntryUiModel>> notesState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m sharedPreferences;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Gson gson;

    /* JADX INFO: renamed from: qb0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CartSharedPreferences.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.utils.CartSharedPreferences$addProduct$1", f = "CartSharedPreferences.kt", l = {64}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class C0973b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f62650b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f62651c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Product f62652d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f62653e;

        /* JADX INFO: renamed from: qb0.b$b$a */
        /* JADX INFO: compiled from: CartSharedPreferences.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.utils.CartSharedPreferences$addProduct$1$1$1", f = "CartSharedPreferences.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "preferences", "Ll30/j0;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements p<MutablePreferences, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62654a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f62655b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f62656c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ b f62657d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, b bVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f62656c = str;
                this.f62657d = bVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super j0> continuation) {
                return ((a) create(mutablePreferences, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f62656c, this.f62657d, continuation);
                aVar.f62655b = obj;
                return aVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                /*
                    r13 = this;
                    java.lang.Object r0 = r13.f62655b
                    androidx.datastore.preferences.core.MutablePreferences r0 = (androidx.datastore.preferences.core.MutablePreferences) r0
                    q30.b.f()
                    int r1 = r13.f62654a
                    if (r1 != 0) goto L81
                    l30.v.b(r14)
                    androidx.datastore.preferences.core.Preferences$Key r14 = qb0.b.d()
                    java.lang.Object r14 = r0.get(r14)
                    java.lang.String r14 = (java.lang.String) r14
                    if (r14 == 0) goto L33
                    qb0.b r1 = r13.f62657d
                    com.google.gson.Gson r1 = qb0.b.c(r1)
                    java.lang.Class<ib0.i[]> r2 = ib0.KVOfflineOrderEntryUiModel[].class
                    java.lang.Object r14 = r1.fromJson(r14, r2)
                    java.lang.String r1 = "fromJson(...)"
                    kotlin.jvm.internal.s.h(r14, r1)
                    java.lang.Object[] r14 = (java.lang.Object[]) r14
                    java.util.List r14 = kotlin.collections.n.r1(r14)
                    if (r14 != 0) goto L38
                L33:
                    java.util.ArrayList r14 = new java.util.ArrayList
                    r14.<init>()
                L38:
                    java.lang.String r1 = r13.f62656c
                    java.util.Iterator r2 = r14.iterator()
                    r3 = 0
                L3f:
                    boolean r4 = r2.hasNext()
                    r5 = -1
                    if (r4 == 0) goto L5a
                    java.lang.Object r4 = r2.next()
                    ib0.i r4 = (ib0.KVOfflineOrderEntryUiModel) r4
                    java.lang.String r4 = r4.getSearchText()
                    boolean r4 = kotlin.jvm.internal.s.e(r4, r1)
                    if (r4 == 0) goto L57
                    goto L5b
                L57:
                    int r3 = r3 + 1
                    goto L3f
                L5a:
                    r3 = r5
                L5b:
                    if (r3 != r5) goto L6d
                    ib0.i r6 = new ib0.i
                    java.lang.String r8 = r13.f62656c
                    r11 = 13
                    r12 = 0
                    r7 = 0
                    r9 = 0
                    r10 = 0
                    r6.<init>(r7, r8, r9, r10, r11, r12)
                    r14.add(r6)
                L6d:
                    androidx.datastore.preferences.core.Preferences$Key r1 = qb0.b.d()
                    qb0.b r2 = r13.f62657d
                    com.google.gson.Gson r2 = qb0.b.c(r2)
                    java.lang.String r14 = r2.toJson(r14)
                    r0.set(r1, r14)
                    l30.j0 r14 = l30.j0.f45804a
                    return r14
                L81:
                    java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r14.<init>(r0)
                    throw r14
                */
                throw new UnsupportedOperationException("Method not decompiled: qb0.b.C0973b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0973b(Product product, b bVar, Continuation<? super C0973b> continuation) {
            super(2, continuation);
            this.f62652d = product;
            this.f62653e = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new C0973b(this.f62652d, this.f62653e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0973b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            String name;
            Object objF = q30.b.f();
            int i11 = this.f62651c;
            if (i11 == 0) {
                v.b(obj);
                Product product = this.f62652d;
                if (product != null && (name = product.getName()) != null) {
                    b bVar = this.f62653e;
                    DataStore dataStore = bVar.dataStore;
                    a aVar = new a(name, bVar, null);
                    this.f62649a = l.a(name);
                    this.f62650b = 0;
                    this.f62651c = 1;
                    if (PreferencesKt.edit(dataStore, aVar, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CartSharedPreferences.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.utils.CartSharedPreferences$clear$1", f = "CartSharedPreferences.kt", l = {110}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62658a;

        /* JADX INFO: compiled from: CartSharedPreferences.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.utils.CartSharedPreferences$clear$1$1", f = "CartSharedPreferences.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "it", "Ll30/j0;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements p<MutablePreferences, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62660a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f62661b;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super j0> continuation) {
                return ((a) create(mutablePreferences, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation);
                aVar.f62661b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                MutablePreferences mutablePreferences = (MutablePreferences) this.f62661b;
                q30.b.f();
                if (this.f62660a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                mutablePreferences.remove(b.f62643h);
                return j0.f45804a;
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f62658a;
            if (i11 == 0) {
                v.b(obj);
                DataStore dataStore = b.this.dataStore;
                a aVar = new a(null);
                this.f62658a = 1;
                if (PreferencesKt.edit(dataStore, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CartSharedPreferences.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.utils.CartSharedPreferences$notesState$1", f = "CartSharedPreferences.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/datastore/preferences/core/Preferences;", "it", "", "Lib0/i;", "<anonymous>", "(Landroidx/datastore/preferences/core/Preferences;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements p<Preferences, Continuation<? super List<KVOfflineOrderEntryUiModel>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f62663b;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = b.this.new d(continuation);
            dVar.f62663b = obj;
            return dVar;
        }

        @Override // z30.p
        public final Object invoke(Preferences preferences, Continuation<? super List<KVOfflineOrderEntryUiModel>> continuation) {
            return ((d) create(preferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Preferences preferences = (Preferences) this.f62663b;
            q30.b.f();
            if (this.f62662a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            String str = (String) preferences.get(b.f62643h);
            if (str != null) {
                Object objFromJson = b.this.gson.fromJson(str, (Class<Object>) KVOfflineOrderEntryUiModel[].class);
                s.h(objFromJson, "fromJson(...)");
                List listR1 = n.r1((Object[]) objFromJson);
                if (listR1 != null) {
                    return listR1;
                }
            }
            return new ArrayList();
        }
    }

    /* JADX INFO: compiled from: CartSharedPreferences.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.utils.CartSharedPreferences$removeNotes$1", f = "CartSharedPreferences.kt", l = {R.styleable.AppCompatTheme_checkboxStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62665a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f62667c;

        /* JADX INFO: compiled from: CartSharedPreferences.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.utils.CartSharedPreferences$removeNotes$1$1", f = "CartSharedPreferences.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "preferences", "Ll30/j0;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements p<MutablePreferences, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62668a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f62669b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b f62670c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f62671d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b bVar, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f62670c = bVar;
                this.f62671d = str;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super j0> continuation) {
                return ((a) create(mutablePreferences, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f62670c, this.f62671d, continuation);
                aVar.f62669b = obj;
                return aVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = r6.f62669b
                    androidx.datastore.preferences.core.MutablePreferences r0 = (androidx.datastore.preferences.core.MutablePreferences) r0
                    q30.b.f()
                    int r1 = r6.f62668a
                    if (r1 != 0) goto L75
                    l30.v.b(r7)
                    androidx.datastore.preferences.core.Preferences$Key r7 = qb0.b.d()
                    java.lang.Object r7 = r0.get(r7)
                    java.lang.String r7 = (java.lang.String) r7
                    if (r7 == 0) goto L33
                    qb0.b r1 = r6.f62670c
                    com.google.gson.Gson r1 = qb0.b.c(r1)
                    java.lang.Class<ib0.i[]> r2 = ib0.KVOfflineOrderEntryUiModel[].class
                    java.lang.Object r7 = r1.fromJson(r7, r2)
                    java.lang.String r1 = "fromJson(...)"
                    kotlin.jvm.internal.s.h(r7, r1)
                    java.lang.Object[] r7 = (java.lang.Object[]) r7
                    java.util.List r7 = kotlin.collections.n.r1(r7)
                    if (r7 != 0) goto L38
                L33:
                    java.util.ArrayList r7 = new java.util.ArrayList
                    r7.<init>()
                L38:
                    java.util.List r1 = kotlin.collections.u.k1(r7)
                    java.lang.String r2 = r6.f62671d
                    java.util.Iterator r1 = r1.iterator()
                L42:
                    boolean r3 = r1.hasNext()
                    if (r3 == 0) goto L61
                    java.lang.Object r3 = r1.next()
                    ib0.i r3 = (ib0.KVOfflineOrderEntryUiModel) r3
                    java.lang.String r4 = r3.getSearchText()
                    if (r4 != 0) goto L56
                    java.lang.String r4 = ""
                L56:
                    r5 = 1
                    boolean r4 = x60.r.Z(r4, r2, r5)
                    if (r4 == 0) goto L42
                    r7.remove(r3)
                    goto L42
                L61:
                    androidx.datastore.preferences.core.Preferences$Key r1 = qb0.b.d()
                    qb0.b r2 = r6.f62670c
                    com.google.gson.Gson r2 = qb0.b.c(r2)
                    java.lang.String r7 = r2.toJson(r7)
                    r0.set(r1, r7)
                    l30.j0 r7 = l30.j0.f45804a
                    return r7
                L75:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: qb0.b.e.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f62667c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new e(this.f62667c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f62665a;
            if (i11 == 0) {
                v.b(obj);
                DataStore dataStore = b.this.dataStore;
                a aVar = new a(b.this, this.f62667c, null);
                this.f62665a = 1;
                if (PreferencesKt.edit(dataStore, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CartSharedPreferences.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.utils.CartSharedPreferences$storeNotes$1", f = "CartSharedPreferences.kt", l = {R.styleable.AppCompatTheme_panelMenuListWidth}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62672a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<KVOfflineOrderEntryUiModel> f62674c;

        /* JADX INFO: compiled from: CartSharedPreferences.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.utils.CartSharedPreferences$storeNotes$1$1", f = "CartSharedPreferences.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "preferences", "Ll30/j0;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements p<MutablePreferences, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62675a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f62676b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b f62677c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ List<KVOfflineOrderEntryUiModel> f62678d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b bVar, List<KVOfflineOrderEntryUiModel> list, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f62677c = bVar;
                this.f62678d = list;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super j0> continuation) {
                return ((a) create(mutablePreferences, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f62677c, this.f62678d, continuation);
                aVar.f62676b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                MutablePreferences mutablePreferences = (MutablePreferences) this.f62676b;
                q30.b.f();
                if (this.f62675a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                mutablePreferences.set(b.f62643h, this.f62677c.gson.toJson(this.f62678d));
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(List<KVOfflineOrderEntryUiModel> list, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f62674c = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new f(this.f62674c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f62672a;
            if (i11 == 0) {
                v.b(obj);
                DataStore dataStore = b.this.dataStore;
                a aVar = new a(b.this, this.f62674c, null);
                this.f62672a = 1;
                if (PreferencesKt.edit(dataStore, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CartSharedPreferences.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.utils.CartSharedPreferences$toggleNote$1", f = "CartSharedPreferences.kt", l = {32}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62679a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f62681c;

        /* JADX INFO: compiled from: CartSharedPreferences.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.utils.CartSharedPreferences$toggleNote$1$1", f = "CartSharedPreferences.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "preferences", "Ll30/j0;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements p<MutablePreferences, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62682a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f62683b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f62684c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ b f62685d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, b bVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f62684c = str;
                this.f62685d = bVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super j0> continuation) {
                return ((a) create(mutablePreferences, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f62684c, this.f62685d, continuation);
                aVar.f62683b = obj;
                return aVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                /*
                    r13 = this;
                    java.lang.Object r0 = r13.f62683b
                    androidx.datastore.preferences.core.MutablePreferences r0 = (androidx.datastore.preferences.core.MutablePreferences) r0
                    q30.b.f()
                    int r1 = r13.f62682a
                    if (r1 != 0) goto L89
                    l30.v.b(r14)
                    androidx.datastore.preferences.core.Preferences$Key r14 = qb0.b.d()
                    java.lang.Object r14 = r0.get(r14)
                    java.lang.String r14 = (java.lang.String) r14
                    if (r14 == 0) goto L33
                    qb0.b r1 = r13.f62685d
                    com.google.gson.Gson r1 = qb0.b.c(r1)
                    java.lang.Class<ib0.i[]> r2 = ib0.KVOfflineOrderEntryUiModel[].class
                    java.lang.Object r14 = r1.fromJson(r14, r2)
                    java.lang.String r1 = "fromJson(...)"
                    kotlin.jvm.internal.s.h(r14, r1)
                    java.lang.Object[] r14 = (java.lang.Object[]) r14
                    java.util.List r14 = kotlin.collections.n.r1(r14)
                    if (r14 != 0) goto L38
                L33:
                    java.util.ArrayList r14 = new java.util.ArrayList
                    r14.<init>()
                L38:
                    java.lang.String r1 = r13.f62684c
                    java.util.Iterator r2 = r14.iterator()
                    r3 = 0
                L3f:
                    boolean r4 = r2.hasNext()
                    r5 = -1
                    if (r4 == 0) goto L5a
                    java.lang.Object r4 = r2.next()
                    ib0.i r4 = (ib0.KVOfflineOrderEntryUiModel) r4
                    java.lang.String r4 = r4.getSearchText()
                    boolean r4 = kotlin.jvm.internal.s.e(r4, r1)
                    if (r4 == 0) goto L57
                    goto L5b
                L57:
                    int r3 = r3 + 1
                    goto L3f
                L5a:
                    r3 = r5
                L5b:
                    if (r3 != r5) goto L72
                    ib0.i r6 = new ib0.i
                    java.lang.String r8 = r13.f62684c
                    r11 = 13
                    r12 = 0
                    r7 = 0
                    r9 = 0
                    r10 = 0
                    r6.<init>(r7, r8, r9, r10, r11, r12)
                    boolean r1 = r14.add(r6)
                    kotlin.coroutines.jvm.internal.b.a(r1)
                    goto L75
                L72:
                    r14.remove(r3)
                L75:
                    androidx.datastore.preferences.core.Preferences$Key r1 = qb0.b.d()
                    qb0.b r2 = r13.f62685d
                    com.google.gson.Gson r2 = qb0.b.c(r2)
                    java.lang.String r14 = r2.toJson(r14)
                    r0.set(r1, r14)
                    l30.j0 r14 = l30.j0.f45804a
                    return r14
                L89:
                    java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r14.<init>(r0)
                    throw r14
                */
                throw new UnsupportedOperationException("Method not decompiled: qb0.b.g.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f62681c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new g(this.f62681c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f62679a;
            if (i11 == 0) {
                v.b(obj);
                DataStore dataStore = b.this.dataStore;
                a aVar = new a(this.f62681c, b.this, null);
                this.f62679a = 1;
                if (PreferencesKt.edit(dataStore, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public b(final Context context, DataStore<Preferences> dataStore) {
        s.i(context, "context");
        s.i(dataStore, "dataStore");
        this.dataStore = dataStore;
        this.coroutineScope = p0.a(e1.a().plus(w2.b(null, 1, null)));
        this.notesState = i.L(dataStore.getData(), new d(null));
        this.sharedPreferences = l30.n.b(new z30.a() { // from class: qb0.a
            @Override // z30.a
            public final Object invoke() {
                return b.k(context);
            }
        });
        this.gson = new Gson();
    }

    private final SharedPreferences i() {
        return (SharedPreferences) this.sharedPreferences.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences k(Context context) {
        return context.getSharedPreferences("CART_SHARED_PREFERENCES", 0);
    }

    public final b2 e(Product product) {
        return k.d(this.coroutineScope, null, null, new C0973b(product, this, null), 3, null);
    }

    public final void f() {
        i().edit().clear().apply();
        k.d(this.coroutineScope, null, null, new c(null), 3, null);
    }

    public final i70.g<List<KVOfflineOrderEntryUiModel>> g() {
        return this.notesState;
    }

    public final List<String> h() {
        String string = i().getString("ONLINE_ENTRIES_IDS", "[]");
        if (string != null) {
            Object objFromJson = this.gson.fromJson(string, (Class<Object>) String[].class);
            s.h(objFromJson, "fromJson(...)");
            List<String> listI1 = n.i1((Object[]) objFromJson);
            if (listI1 != null) {
                return listI1;
            }
        }
        return u.n();
    }

    public final b2 j(String text) {
        s.i(text, "text");
        return k.d(this.coroutineScope, null, null, new e(text, null), 3, null);
    }

    public final void l(List<KVOfflineOrderEntryUiModel> offlineEntries) {
        s.i(offlineEntries, "offlineEntries");
        k.d(this.coroutineScope, null, null, new f(offlineEntries, null), 3, null);
    }

    public final void m(String id2, boolean isSelected) {
        s.i(id2, "id");
        Object objFromJson = this.gson.fromJson(i().getString("ONLINE_ENTRIES_IDS", "[]"), (Class<Object>) String[].class);
        s.h(objFromJson, "fromJson(...)");
        List listR1 = n.r1((Object[]) objFromJson);
        if (isSelected) {
            listR1.add(id2);
        } else {
            listR1.remove(id2);
        }
        i().edit().putString("ONLINE_ENTRIES_IDS", this.gson.toJson(listR1)).apply();
    }

    public final b2 n(String text) {
        s.i(text, "text");
        return k.d(this.coroutineScope, null, null, new g(text, null), 3, null);
    }
}
