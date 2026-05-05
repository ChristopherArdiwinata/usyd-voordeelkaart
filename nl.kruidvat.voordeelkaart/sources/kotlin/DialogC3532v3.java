package kotlin;

import android.graphics.Outline;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.Window;
import androidx.compose.ui.platform.l3;
import androidx.compose.ui.window.w;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.core.view.z0;
import androidx.view.C1400h1;
import androidx.view.C1402i1;
import androidx.view.b0;
import androidx.view.p;
import ba.l;
import com.adyen.threeds2.R;
import f70.k;
import f70.o0;
import i2.o;
import java.util.UUID;
import kotlin.AbstractC3818e0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.e;
import l6.i;
import l6.u;
import w3.c0;
import w3.y1;

/* JADX INFO: renamed from: v3.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ModalBottomSheet.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001<Ba\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010#\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b#\u0010$J3\u0010%\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0004¢\u0006\u0004\b'\u0010(J\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010(R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00105R\u0014\u00108\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00107R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010:¨\u0006="}, d2 = {"Lv3/v3;", "Landroidx/activity/p;", "Landroidx/compose/ui/platform/l3;", "Lkotlin/Function0;", "Ll30/j0;", "onDismissRequest", "Lv3/x4;", "properties", "Lv4/r1;", "contentColor", "Landroid/view/View;", "composeView", "Ll6/u;", "layoutDirection", "Ll6/e;", "density", "Ljava/util/UUID;", "dialogId", "Li2/b;", "", "Li2/o;", "predictiveBackProgress", "Lf70/o0;", "scope", "<init>", "(Lz30/a;Lv3/x4;JLandroid/view/View;Ll6/u;Ll6/e;Ljava/util/UUID;Li2/b;Lf70/o0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "i", "(Ll6/u;)V", "Landroidx/compose/ui/window/w;", "securePolicy", "j", "(Landroidx/compose/ui/window/w;)V", "Lz3/e0;", "parentComposition", "children", "h", "(Lz3/e0;Lz30/p;)V", "k", "(Lz30/a;Lv3/x4;JLl6/u;)V", "g", "()V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "cancel", "d", "Lz30/a;", "e", "Lv3/x4;", "f", "J", "Landroid/view/View;", "Lv3/t3;", "Lv3/t3;", "dialogLayout", "Ll6/i;", "F", "maxSupportedElevation", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class DialogC3532v3 extends p implements l3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private z30.a<j0> onDismissRequest;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private C3561x4 properties;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long contentColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final View composeView;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final C3504t3 dialogLayout;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final float maxSupportedElevation;

    /* JADX INFO: renamed from: v3.v3$a */
    /* JADX INFO: compiled from: ModalBottomSheet.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"v3/v3$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "result", "Ll30/j0;", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline result) {
            result.setRect(0, 0, view.getWidth(), view.getHeight());
            result.setAlpha(0.0f);
        }
    }

    /* JADX INFO: renamed from: v3.v3$b */
    /* JADX INFO: compiled from: ModalBottomSheet.android.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lv3/v3$b;", "Landroidx/activity/b0;", "", "isEnabled", "Lf70/o0;", "scope", "Li2/b;", "", "Li2/o;", "predictiveBackProgress", "Lkotlin/Function0;", "Ll30/j0;", "onDismissRequest", "<init>", "(ZLf70/o0;Li2/b;Lz30/a;)V", "Landroidx/activity/b;", "backEvent", "handleOnBackStarted", "(Landroidx/activity/b;)V", "handleOnBackProgressed", "handleOnBackPressed", "()V", "handleOnBackCancelled", "a", "Lf70/o0;", "getScope", "()Lf70/o0;", "b", "Li2/b;", "()Li2/b;", "c", "Lz30/a;", "getOnDismissRequest", "()Lz30/a;", "setOnDismissRequest", "(Lz30/a;)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b extends b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final o0 scope;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final i2.b<Float, o> predictiveBackProgress;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private z30.a<j0> onDismissRequest;

        /* JADX INFO: renamed from: v3.v3$b$a */
        /* JADX INFO: compiled from: ModalBottomSheet.android.kt */
        @f(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackCancelled$1", f = "ModalBottomSheet.android.kt", l = {638}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f79525a;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return b.this.new a(continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f79525a;
                if (i11 == 0) {
                    v.b(obj);
                    i2.b<Float, o> bVarA = b.this.a();
                    Float fC = kotlin.coroutines.jvm.internal.b.c(0.0f);
                    this.f79525a = 1;
                    if (i2.b.h(bVarA, fC, null, null, null, this, 14, null) == objF) {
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

        /* JADX INFO: renamed from: v3.v3$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ModalBottomSheet.android.kt */
        @f(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackProgressed$1", f = "ModalBottomSheet.android.kt", l = {627}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C1170b extends m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f79527a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.view.b f79529c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1170b(androidx.view.b bVar, Continuation<? super C1170b> continuation) {
                super(2, continuation);
                this.f79529c = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return b.this.new C1170b(this.f79529c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C1170b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f79527a;
                if (i11 == 0) {
                    v.b(obj);
                    i2.b<Float, o> bVarA = b.this.a();
                    Float fC = kotlin.coroutines.jvm.internal.b.c(y1.f82861a.a(this.f79529c.getProgress()));
                    this.f79527a = 1;
                    if (bVarA.x(fC, this) == objF) {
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

        /* JADX INFO: renamed from: v3.v3$b$c */
        /* JADX INFO: compiled from: ModalBottomSheet.android.kt */
        @f(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackStarted$1", f = "ModalBottomSheet.android.kt", l = {620}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class c extends m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f79530a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.view.b f79532c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(androidx.view.b bVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f79532c = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return b.this.new c(this.f79532c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f79530a;
                if (i11 == 0) {
                    v.b(obj);
                    i2.b<Float, o> bVarA = b.this.a();
                    Float fC = kotlin.coroutines.jvm.internal.b.c(y1.f82861a.a(this.f79532c.getProgress()));
                    this.f79530a = 1;
                    if (bVarA.x(fC, this) == objF) {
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

        public b(boolean z11, o0 o0Var, i2.b<Float, o> bVar, z30.a<j0> aVar) {
            super(z11);
            this.scope = o0Var;
            this.predictiveBackProgress = bVar;
            this.onDismissRequest = aVar;
        }

        public final i2.b<Float, o> a() {
            return this.predictiveBackProgress;
        }

        @Override // androidx.view.b0
        public void handleOnBackCancelled() {
            k.d(this.scope, null, null, new a(null), 3, null);
        }

        @Override // androidx.view.b0
        public void handleOnBackPressed() {
            this.onDismissRequest.invoke();
        }

        @Override // androidx.view.b0
        public void handleOnBackProgressed(androidx.view.b backEvent) {
            k.d(this.scope, null, null, new C1170b(backEvent, null), 3, null);
        }

        @Override // androidx.view.b0
        public void handleOnBackStarted(androidx.view.b backEvent) {
            k.d(this.scope, null, null, new c(backEvent, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: v3.v3$c */
    /* JADX INFO: compiled from: ModalBottomSheet.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f79533a;

        static {
            int[] iArr = new int[u.values().length];
            try {
                iArr[u.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f79533a = iArr;
        }
    }

    public /* synthetic */ DialogC3532v3(z30.a aVar, C3561x4 c3561x4, long j11, View view, u uVar, e eVar, UUID uuid, i2.b bVar, o0 o0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, c3561x4, j11, view, uVar, eVar, uuid, bVar, o0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(DialogC3532v3 dialogC3532v3) {
        dialogC3532v3.onDismissRequest.invoke();
        return j0.f45804a;
    }

    private final void i(u layoutDirection) {
        C3504t3 c3504t3 = this.dialogLayout;
        int i11 = c.f79533a[layoutDirection.ordinal()];
        int i12 = 1;
        if (i11 == 1) {
            i12 = 0;
        } else if (i11 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        c3504t3.setLayoutDirection(i12);
    }

    private final void j(w securePolicy) {
        boolean zA = c0.a(securePolicy, C3266d5.m(this.composeView));
        Window window = getWindow();
        s.f(window);
        window.setFlags(zA ? 8192 : -8193, 8192);
    }

    public final void g() {
        this.dialogLayout.e();
    }

    public final void h(AbstractC3818e0 parentComposition, z30.p<? super InterfaceC3901q, ? super Integer, j0> children) {
        this.dialogLayout.setContent(parentComposition, children);
    }

    public final void k(z30.a<j0> onDismissRequest, C3561x4 properties, long contentColor, u layoutDirection) {
        this.onDismissRequest = onDismissRequest;
        this.properties = properties;
        this.contentColor = contentColor;
        j(properties.getSecurePolicy());
        i(layoutDirection);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent = super.onTouchEvent(event);
        if (zOnTouchEvent) {
            this.onDismissRequest.invoke();
        }
        return zOnTouchEvent;
    }

    private DialogC3532v3(z30.a<j0> aVar, C3561x4 c3561x4, long j11, View view, u uVar, e eVar, UUID uuid, i2.b<Float, o> bVar, o0 o0Var) {
        super(new ContextThemeWrapper(view.getContext(), C3372k6.f78441a), 0, 2, null);
        this.onDismissRequest = aVar;
        this.properties = c3561x4;
        this.contentColor = j11;
        this.composeView = view;
        float fJ = i.j(8);
        this.maxSupportedElevation = fJ;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        z0.b(window, false);
        C3504t3 c3504t3 = new C3504t3(getContext(), window);
        c3504t3.setTag(o4.o.I, "Dialog:" + uuid);
        c3504t3.setClipChildren(false);
        c3504t3.setElevation(eVar.O1(fJ));
        c3504t3.setOutlineProvider(new a());
        this.dialogLayout = c3504t3;
        setContentView(c3504t3);
        C1400h1.b(c3504t3, C1400h1.a(view));
        C1402i1.b(c3504t3, C1402i1.a(view));
        l.b(c3504t3, l.a(view));
        k(this.onDismissRequest, this.properties, this.contentColor, uVar);
        WindowInsetsControllerCompat windowInsetsControllerCompatA = z0.a(window, window.getDecorView());
        Boolean isAppearanceLightStatusBars = this.properties.getIsAppearanceLightStatusBars();
        windowInsetsControllerCompatA.d(isAppearanceLightStatusBars != null ? isAppearanceLightStatusBars.booleanValue() : C3266d5.l(this.contentColor));
        Boolean isAppearanceLightNavigationBars = this.properties.getIsAppearanceLightNavigationBars();
        windowInsetsControllerCompatA.c(isAppearanceLightNavigationBars != null ? isAppearanceLightNavigationBars.booleanValue() : C3266d5.l(this.contentColor));
        getOnBackPressedDispatcher().i(this, new b(this.properties.getShouldDismissOnBackPress(), o0Var, bVar, new z30.a() { // from class: v3.u3
            @Override // z30.a
            public final Object invoke() {
                return DialogC3532v3.f(this.f79443a);
            }
        }));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }
}
