package j8;

import android.content.Context;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import com.adyen.threeds2.R;
import d8.s;
import kotlin.AppWidgetId;
import kotlin.C1914f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import p8.c;
import p8.d;
import q30.b;
import z30.p;

/* JADX INFO: compiled from: GlanceAppWidgetState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aX\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u00052\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0086@¢\u0006\u0004\b\u000b\u0010\f\u001aD\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"T", "Landroid/content/Context;", "context", "Lp8/c;", "definition", "Ld8/s;", "glanceId", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "updateState", "b", "(Landroid/content/Context;Lp8/c;Ld8/s;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/datastore/preferences/core/MutablePreferences;", "Ll30/j0;", "a", "(Landroid/content/Context;Ld8/s;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: j8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GlanceAppWidgetState.kt */
    @f(c = "androidx.glance.appwidget.state.GlanceAppWidgetStateKt$updateAppWidgetState$4", f = "GlanceAppWidgetState.kt", l = {R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Landroidx/datastore/preferences/core/Preferences;", "it"}, k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0586a extends m implements p<Preferences, Continuation<? super Preferences>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f41562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<MutablePreferences, Continuation<? super j0>, Object> f41563c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0586a(p<? super MutablePreferences, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super C0586a> continuation) {
            super(2, continuation);
            this.f41563c = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            C0586a c0586a = new C0586a(this.f41563c, continuation);
            c0586a.f41562b = obj;
            return c0586a;
        }

        @Override // z30.p
        public final Object invoke(Preferences preferences, Continuation<? super Preferences> continuation) {
            return ((C0586a) create(preferences, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f41561a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                MutablePreferences mutablePreferences = (MutablePreferences) this.f41562b;
                v.b(obj);
                return mutablePreferences;
            }
            v.b(obj);
            MutablePreferences mutablePreferences2 = ((Preferences) this.f41562b).toMutablePreferences();
            p<MutablePreferences, Continuation<? super j0>, Object> pVar = this.f41563c;
            this.f41562b = mutablePreferences2;
            this.f41561a = 1;
            return pVar.invoke(mutablePreferences2, this) == objF ? objF : mutablePreferences2;
        }
    }

    public static final Object a(Context context, s sVar, p<? super MutablePreferences, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j0> continuation) {
        Object objB = b(context, d.f61123a, sVar, new C0586a(pVar, null), continuation);
        return objB == b.f() ? objB : j0.f45804a;
    }

    public static final <T> Object b(Context context, c<T> cVar, s sVar, p<? super T, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super T> continuation) {
        if (sVar instanceof AppWidgetId) {
            return p8.b.f61098a.e(context, cVar, C1914f.b(((AppWidgetId) sVar).getAppWidgetId()), pVar, continuation);
        }
        throw new IllegalArgumentException("The glance ID is not the one of an App Widget");
    }
}
