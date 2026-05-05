package dv;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import androidx.datastore.preferences.SharedPreferencesMigrationKt;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesFactory;
import androidx.datastore.preferences.core.PreferencesKt;
import com.adyen.threeds2.R;
import f70.j;
import g40.l;
import i70.g;
import i70.i;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: compiled from: JavaDataStorage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0010\u001a\u00020\u000f\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u000f2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R%\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0(*\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"Ldv/c;", "", "Landroid/content/Context;", "context", "", "name", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "T", "Landroidx/datastore/preferences/core/Preferences$Key;", "key", "defaultValue", "j", "(Landroidx/datastore/preferences/core/Preferences$Key;Ljava/lang/Object;)Ljava/lang/Object;", "value", "Landroidx/datastore/preferences/core/Preferences;", "k", "(Landroidx/datastore/preferences/core/Preferences$Key;Ljava/lang/Object;)Landroidx/datastore/preferences/core/Preferences;", "", "h", "()Ljava/util/Map;", "Lkotlin/Function1;", "Landroidx/datastore/preferences/core/MutablePreferences;", "Ll30/j0;", "transform", "g", "(Lz30/l;)Landroidx/datastore/preferences/core/Preferences;", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Ljava/lang/ThreadLocal;", "", "c", "Ljava/lang/ThreadLocal;", "editLock", "Landroidx/datastore/core/DataStore;", "d", "Lc40/c;", "i", "(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", "dataStore", "e", "Landroidx/datastore/core/DataStore;", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f24568f = {o0.i(new h0(c.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ThreadLocal<Boolean> editLock;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final c40.c dataStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final DataStore<Preferences> dataStore;

    /* JADX INFO: compiled from: JavaDataStorage.kt */
    @f(c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1", f = "JavaDataStorage.kt", l = {220}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Landroidx/datastore/preferences/core/Preferences;", "<anonymous>", "(Lf70/o0;)Landroidx/datastore/preferences/core/Preferences;"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<f70.o0, Continuation<? super Preferences>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24574a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l<MutablePreferences, j0> f24576c;

        /* JADX INFO: renamed from: dv.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: JavaDataStorage.kt */
        @f(c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1$1", f = "JavaDataStorage.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "it", "Ll30/j0;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0348a extends m implements p<MutablePreferences, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f24577a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f24578b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z30.l<MutablePreferences, j0> f24579c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0348a(z30.l<? super MutablePreferences, j0> lVar, Continuation<? super C0348a> continuation) {
                super(2, continuation);
                this.f24579c = lVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super j0> continuation) {
                return ((C0348a) create(mutablePreferences, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C0348a c0348a = new C0348a(this.f24579c, continuation);
                c0348a.f24578b = obj;
                return c0348a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f24577a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                this.f24579c.invoke((MutablePreferences) this.f24578b);
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.l<? super MutablePreferences, j0> lVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f24576c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return c.this.new a(this.f24576c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super Preferences> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f24574a;
            try {
                if (i11 == 0) {
                    v.b(obj);
                    if (s.e(c.this.editLock.get(), kotlin.coroutines.jvm.internal.b.a(true))) {
                        throw new IllegalStateException("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                    }
                    c.this.editLock.set(kotlin.coroutines.jvm.internal.b.a(true));
                    DataStore dataStore = c.this.dataStore;
                    C0348a c0348a = new C0348a(this.f24576c, null);
                    this.f24574a = 1;
                    obj = PreferencesKt.edit(dataStore, c0348a, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                return (Preferences) obj;
            } finally {
                c.this.editLock.set(kotlin.coroutines.jvm.internal.b.a(false));
            }
        }
    }

    /* JADX INFO: compiled from: JavaDataStorage.kt */
    @f(c = "com.google.firebase.datastorage.JavaDataStorage$getAllSync$1", f = "JavaDataStorage.kt", l = {170}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "<anonymous>", "(Lf70/o0;)Ljava/util/Map;"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements p<f70.o0, Continuation<? super Map<Preferences.Key<?>, ? extends Object>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24580a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return c.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super Map<Preferences.Key<?>, ? extends Object>> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Map<Preferences.Key<?>, Object> mapAsMap;
            Object objF = q30.b.f();
            int i11 = this.f24580a;
            if (i11 == 0) {
                v.b(obj);
                g data = c.this.dataStore.getData();
                this.f24580a = 1;
                obj = i.D(data, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            Preferences preferences = (Preferences) obj;
            return (preferences == null || (mapAsMap = preferences.asMap()) == null) ? r0.i() : mapAsMap;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JavaDataStorage.kt */
    @f(c = "com.google.firebase.datastorage.JavaDataStorage$getSync$1", f = "JavaDataStorage.kt", l = {104}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class C0349c<T> extends m implements p<f70.o0, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24582a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Preferences.Key<T> f24584c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ T f24585d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0349c(Preferences.Key<T> key, T t11, Continuation<? super C0349c> continuation) {
            super(2, continuation);
            this.f24584c = key;
            this.f24585d = t11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return c.this.new C0349c(this.f24584c, this.f24585d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super T> continuation) {
            return ((C0349c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object objF = q30.b.f();
            int i11 = this.f24582a;
            if (i11 == 0) {
                v.b(obj);
                g<T> data = c.this.dataStore.getData();
                this.f24582a = 1;
                obj = i.D(data, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            Preferences preferences = (Preferences) obj;
            return (preferences == null || (obj2 = preferences.get(this.f24584c)) == null) ? this.f24585d : obj2;
        }
    }

    /* JADX INFO: compiled from: JavaDataStorage.kt */
    @f(c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1", f = "JavaDataStorage.kt", l = {145}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Landroidx/datastore/preferences/core/Preferences;", "<anonymous>", "(Lf70/o0;)Landroidx/datastore/preferences/core/Preferences;"}, k = 3, mv = {2, 0, 0})
    static final class d extends m implements p<f70.o0, Continuation<? super Preferences>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24586a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Preferences.Key<T> f24588c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ T f24589d;

        /* JADX INFO: compiled from: JavaDataStorage.kt */
        @f(c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1$1", f = "JavaDataStorage.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "it", "Ll30/j0;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends m implements p<MutablePreferences, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f24590a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f24591b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Preferences.Key<T> f24592c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ T f24593d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Preferences.Key<T> key, T t11, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f24592c = key;
                this.f24593d = t11;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super j0> continuation) {
                return ((a) create(mutablePreferences, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f24592c, this.f24593d, continuation);
                aVar.f24591b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f24590a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                ((MutablePreferences) this.f24591b).set(this.f24592c, this.f24593d);
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Preferences.Key<T> key, T t11, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f24588c = key;
            this.f24589d = t11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return c.this.new d(this.f24588c, this.f24589d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super Preferences> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f24586a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            DataStore dataStore = c.this.dataStore;
            a aVar = new a(this.f24588c, this.f24589d, null);
            this.f24586a = 1;
            Object objEdit = PreferencesKt.edit(dataStore, aVar, this);
            return objEdit == objF ? objF : objEdit;
        }
    }

    public c(Context context, String name) {
        s.i(context, "context");
        s.i(name, "name");
        this.context = context;
        this.name = name;
        this.editLock = new ThreadLocal<>();
        this.dataStore = PreferenceDataStoreDelegateKt.preferencesDataStore$default(name, new ReplaceFileCorruptionHandler(new z30.l() { // from class: dv.a
            @Override // z30.l
            public final Object invoke(Object obj) {
                return c.e(this.f24566a, (CorruptionException) obj);
            }
        }), new z30.l() { // from class: dv.b
            @Override // z30.l
            public final Object invoke(Object obj) {
                return c.f(this.f24567a, (Context) obj);
            }
        }, null, 8, null);
        this.dataStore = i(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Preferences e(c cVar, CorruptionException ex2) {
        s.i(ex2, "ex");
        Log.w(o0.c(c.class).u(), "CorruptionException in " + cVar.name + " DataStore running in process " + Process.myPid(), ex2);
        return PreferencesFactory.createEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f(c cVar, Context it) {
        s.i(it, "it");
        return u.e(SharedPreferencesMigrationKt.SharedPreferencesMigration$default(it, cVar.name, null, 4, null));
    }

    private final DataStore<Preferences> i(Context context) {
        return (DataStore) this.dataStore.getValue(context, f24568f[0]);
    }

    public final Preferences g(z30.l<? super MutablePreferences, j0> transform) {
        s.i(transform, "transform");
        return (Preferences) j.b(null, new a(transform, null), 1, null);
    }

    public final Map<Preferences.Key<?>, Object> h() {
        return (Map) j.b(null, new b(null), 1, null);
    }

    public final <T> T j(Preferences.Key<T> key, T defaultValue) {
        s.i(key, "key");
        return (T) j.b(null, new C0349c(key, defaultValue, null), 1, null);
    }

    public final <T> Preferences k(Preferences.Key<T> key, T value) {
        s.i(key, "key");
        return (Preferences) j.b(null, new d(key, value, null), 1, null);
    }
}
