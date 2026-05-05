package je0;

import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: compiled from: KVLoyaltyCardWidgetHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\"\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\"\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\f"}, d2 = {"Landroid/content/Context;", "context", "", "cardNumber", "Ll30/j0;", "b", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/datastore/preferences/core/Preferences$Key;", "a", "Landroidx/datastore/preferences/core/Preferences$Key;", "()Landroidx/datastore/preferences/core/Preferences$Key;", "CARD_NUMBER_KEY", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Preferences.Key<String> f41944a = PreferencesKeys.stringKey("user_card_number");

    /* JADX INFO: compiled from: KVLoyaltyCardWidgetHelper.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.widget.KVLoyaltyCardWidgetHelperKt", f = "KVLoyaltyCardWidgetHelper.kt", l = {15, 25, 28}, m = "updateLoyaltyWidgetState", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f41945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f41946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f41947c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f41948d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f41949e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f41950f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f41951g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f41952h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f41953i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f41954j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f41955k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f41956l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f41957m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f41958n;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f41957m = obj;
            this.f41958n |= Integer.MIN_VALUE;
            return d.b(null, null, this);
        }
    }

    /* JADX INFO: compiled from: KVLoyaltyCardWidgetHelper.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.widget.KVLoyaltyCardWidgetHelperKt$updateLoyaltyWidgetState$3$1", f = "KVLoyaltyCardWidgetHelper.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/MutablePreferences;", "prefs", "Ll30/j0;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends m implements p<MutablePreferences, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f41960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f41961c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f41961c = str;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super j0> continuation) {
            return ((b) create(mutablePreferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f41961c, continuation);
            bVar.f41960b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.f41960b;
            q30.b.f();
            if (this.f41959a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            mutablePreferences.set(d.a(), this.f41961c);
            return j0.f45804a;
        }
    }

    public static final Preferences.Key<String> a() {
        return f41944a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00db, code lost:
    
        if (r5 == r3) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0196, code lost:
    
        if (r10.m(r14, r7, r2) != r3) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0196 -> B:14:0x005d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(android.content.Context r17, java.lang.String r18, kotlin.coroutines.Continuation<? super l30.j0> r19) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: je0.d.b(android.content.Context, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
