package oe0;

import aa0.o;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.view.InterfaceC1403j;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.camera.MFEAndroidCameraParameters;
import com.modiface.mfemakeupkit.MFEMakeupEngine;
import com.modiface.mfemakeupkit.data.MFEMakeupRenderingParameters;
import com.modiface.mfemakeupkit.data.MFETrackingData;
import com.modiface.mfemakeupkit.effects.MFEMakeupLook;
import com.modiface.mfemakeupkit.utils.MFEMakeupProductInfoParser;
import com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView;
import com.modiface.mfemakeupkit.widgets.MFEMakeupView;
import f70.a0;
import f70.e1;
import f70.k;
import f70.o0;
import f70.p0;
import f70.w2;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import lk0.a;
import org.json.JSONArray;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: ModifaceManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 Z2\u00020\u00012\u00020\u0002:\u0001?B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JQ\u0010!\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001d2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b*\u0010)J7\u00102\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u001e2\u0016\u00101\u001a\u0012\u0012\u0004\u0012\u00020/0.j\b\u0012\u0004\u0012\u00020/`0H\u0016¢\u0006\u0004\b2\u00103J'\u00107\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u00032\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0001\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u000b¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001e\u0010V\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010BR$\u0010Y\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006["}, d2 = {"Loe0/d;", "Lcom/modiface/mfemakeupkit/MFEMakeupEngine$MFEMakeupEngineErrorCallback;", "Landroidx/lifecycle/j;", "", "isFrontCamera", "Lkotlin/Function0;", "Landroid/content/Context;", "contextProvider", "<init>", "(ZLz30/a;)V", "context", "Ll30/j0;", "n", "(Landroid/content/Context;)V", "t", "(Landroid/content/Context;)Z", "l", "", "photoUrl", "r", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/graphics/Bitmap;", "bitmap", "u", "(Landroid/graphics/Bitmap;)V", "Lcom/modiface/mfemakeupkit/widgets/MFEMakeupView;", "mainMakeupView", "Lcom/modiface/mfemakeupkit/widgets/MFEBeforeAfterMakeupView;", "splitMakeupView", "Lkotlin/Function1;", "Lcom/modiface/mfemakeupkit/MFEMakeupEngine$ErrorType;", "onEngineErrors", "onEngineSetup", "o", "(Ljava/lang/String;Lcom/modiface/mfemakeupkit/widgets/MFEMakeupView;Lcom/modiface/mfemakeupkit/widgets/MFEBeforeAfterMakeupView;Lz30/l;Lz30/a;)V", "shadeArrayJson", "m", "(Ljava/lang/String;)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onPause", "(Landroidx/lifecycle/LifecycleOwner;)V", "onResume", "Lcom/modiface/mfemakeupkit/MFEMakeupEngine$ErrorSeverity;", "severity", "errorType", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "errors", "onMakeupEngineError", "(Lcom/modiface/mfemakeupkit/MFEMakeupEngine$ErrorSeverity;Lcom/modiface/mfemakeupkit/MFEMakeupEngine$ErrorType;Ljava/util/ArrayList;)V", "showDefaultDivider", "Lcom/modiface/mfemakeupkit/widgets/MFEBeforeAfterMakeupView$BeforeViewSide;", "splitSide", "s", "(Lcom/modiface/mfemakeupkit/widgets/MFEBeforeAfterMakeupView;ZLcom/modiface/mfemakeupkit/widgets/MFEBeforeAfterMakeupView$BeforeViewSide;)V", "", "progressRatio", "x", "(Lcom/modiface/mfemakeupkit/widgets/MFEBeforeAfterMakeupView;F)V", "k", "()V", "a", "Z", "b", "Lz30/a;", "Lcom/modiface/mfemakeupkit/MFEMakeupEngine;", "c", "Lcom/modiface/mfemakeupkit/MFEMakeupEngine;", "engine", "Lcom/modiface/mfemakeupkit/effects/MFEMakeupLook;", "d", "Lcom/modiface/mfemakeupkit/effects/MFEMakeupLook;", "look", "e", "Lcom/modiface/mfemakeupkit/widgets/MFEBeforeAfterMakeupView$BeforeViewSide;", "Lf70/a0;", "f", "Lf70/a0;", "job", "Lf70/o0;", "g", "Lf70/o0;", "scope", "h", "onSetup", "i", "Lz30/l;", "onError", "j", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements MFEMakeupEngine.MFEMakeupEngineErrorCallback, InterfaceC1403j {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f57941k = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isFrontCamera;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.a<Context> contextProvider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private MFEMakeupEngine engine;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private MFEMakeupLook look;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private MFEBeforeAfterMakeupView.BeforeViewSide splitSide;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final a0 job;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final o0 scope;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private z30.a<j0> onSetup;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private l<? super MFEMakeupEngine.ErrorType, j0> onError;

    /* JADX INFO: compiled from: ModifaceManager.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57951a;

        static {
            int[] iArr = new int[MFEBeforeAfterMakeupView.BeforeViewSide.values().length];
            try {
                iArr[MFEBeforeAfterMakeupView.BeforeViewSide.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MFEBeforeAfterMakeupView.BeforeViewSide.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MFEBeforeAfterMakeupView.BeforeViewSide.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MFEBeforeAfterMakeupView.BeforeViewSide.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f57951a = iArr;
        }
    }

    /* JADX INFO: compiled from: ModifaceManager.kt */
    @f(c = "nl.kruidvat.customer.modiface.ModiFaceManager$clear$1", f = "ModifaceManager.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57952a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f57952a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            MFEMakeupEngine mFEMakeupEngine = d.this.engine;
            if (mFEMakeupEngine != null) {
                mFEMakeupEngine.clearMakeupLook();
            }
            MFEMakeupEngine mFEMakeupEngine2 = d.this.engine;
            if (mFEMakeupEngine2 != null) {
                mFEMakeupEngine2.close();
            }
            d.this.engine = null;
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: oe0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ModifaceManager.kt */
    @f(c = "nl.kruidvat.customer.modiface.ModiFaceManager$renderLook$1", f = "ModifaceManager.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class C0894d extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57954a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f57956c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0894d(String str, Continuation<? super C0894d> continuation) {
            super(2, continuation);
            this.f57956c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new C0894d(this.f57956c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0894d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f57954a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            MFEMakeupEngine mFEMakeupEngine = d.this.engine;
            if (mFEMakeupEngine != null) {
                mFEMakeupEngine.clearMakeupLook();
            }
            String str = this.f57956c;
            if (str != null) {
                d dVar = d.this;
                try {
                    MFEMakeupLook lookFromJSONArray = MFEMakeupProductInfoParser.parseLookFromJSONArray(new JSONArray(str));
                    s.h(lookFromJSONArray, "parseLookFromJSONArray(...)");
                    dVar.look = lookFromJSONArray;
                    MFEMakeupEngine mFEMakeupEngine2 = dVar.engine;
                    if (mFEMakeupEngine2 != null) {
                        mFEMakeupEngine2.setMakeupLook(dVar.look);
                    }
                    lk0.a.INSTANCE.h("ModiFace").a("look " + str, new Object[0]);
                } catch (Exception unused) {
                }
            }
            return j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(boolean z11, z30.a<? extends Context> contextProvider) {
        s.i(contextProvider, "contextProvider");
        this.isFrontCamera = z11;
        this.contextProvider = contextProvider;
        this.look = new MFEMakeupLook();
        this.splitSide = MFEBeforeAfterMakeupView.BeforeViewSide.LEFT;
        a0 a0VarB = w2.b(null, 1, null);
        this.job = a0VarB;
        this.scope = p0.a(e1.a().plus(a0VarB));
    }

    private final boolean l(Context context) {
        return b7.a.a(context, "android.permission.CAMERA") == 0;
    }

    private final void n(Context context) {
        MFEAndroidCameraParameters mFEAndroidCameraParameters = new MFEAndroidCameraParameters();
        mFEAndroidCameraParameters.isFrontCamera = this.isFrontCamera;
        MFEMakeupEngine mFEMakeupEngine = this.engine;
        if (mFEMakeupEngine != null) {
            mFEMakeupEngine.setCameraParameters(context, mFEAndroidCameraParameters);
        }
        t(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void p(d dVar, String str, MFEMakeupView mFEMakeupView, MFEBeforeAfterMakeupView mFEBeforeAfterMakeupView, l lVar, z30.a aVar, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            lVar = null;
        }
        if ((i11 & 16) != 0) {
            aVar = null;
        }
        dVar.o(str, mFEMakeupView, mFEBeforeAfterMakeupView, lVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q() {
        lk0.a.INSTANCE.h("ModiFace").a("loadResources", new Object[0]);
    }

    private final void r(Context context, String photoUrl) {
        com.bumptech.glide.b.t(context).h().M0(photoUrl).e(ln.a.f48706a).F0(new e());
    }

    private final boolean t(Context context) {
        boolean zL = l(context);
        if (zL) {
            MFEMakeupEngine mFEMakeupEngine = this.engine;
            if (mFEMakeupEngine != null) {
                mFEMakeupEngine.startRunningWithCamera(context);
            }
            z30.a<j0> aVar = this.onSetup;
            if (aVar != null) {
                aVar.invoke();
            }
        }
        return zL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(Bitmap bitmap) {
        MFEMakeupEngine mFEMakeupEngine = this.engine;
        if (mFEMakeupEngine != null) {
            mFEMakeupEngine.startRunningWithPhoto(bitmap, true, new MFEMakeupEngine.MFEMakeupEngineDetectionCallback() { // from class: oe0.b
                @Override // com.modiface.mfemakeupkit.MFEMakeupEngine.MFEMakeupEngineDetectionCallback
                public final void onMFEMakeupFinishedDetection(MFETrackingData mFETrackingData) {
                    d.v(mFETrackingData);
                }
            }, new MFEMakeupEngine.MFEMakeupEngineImageProcessedCallback() { // from class: oe0.c
                @Override // com.modiface.mfemakeupkit.MFEMakeupEngine.MFEMakeupEngineImageProcessedCallback
                public final void onMFEMakeupFinishedProcessingImage(MFETrackingData mFETrackingData) {
                    d.w(this.f57939a, mFETrackingData);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(MFETrackingData trackingData) {
        s.i(trackingData, "trackingData");
        if (trackingData.hasFacePoints()) {
            return;
        }
        lk0.a.INSTANCE.h("ModiFace").a("not tracking face", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(d dVar, MFETrackingData mFETrackingData) {
        s.i(mFETrackingData, "<unused var>");
        z30.a<j0> aVar = dVar.onSetup;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // androidx.view.InterfaceC1403j
    public /* bridge */ void f(LifecycleOwner lifecycleOwner) {
        super.f(lifecycleOwner);
    }

    public final synchronized void k() {
        k.d(this.scope, e1.c(), null, new c(null), 2, null);
    }

    public final void m(String shadeArrayJson) {
        k.d(this.scope, e1.c(), null, new C0894d(shadeArrayJson, null), 2, null);
    }

    public final synchronized void o(String photoUrl, MFEMakeupView mainMakeupView, MFEBeforeAfterMakeupView splitMakeupView, l<? super MFEMakeupEngine.ErrorType, j0> onEngineErrors, z30.a<j0> onEngineSetup) {
        s.i(mainMakeupView, "mainMakeupView");
        s.i(splitMakeupView, "splitMakeupView");
        a.Companion companion = lk0.a.INSTANCE;
        companion.h("ModiFace").a("setupEngine", new Object[0]);
        if (this.engine != null) {
            companion.h("ModiFace").f("Clear ModifaceManager first", new Object[0]);
            return;
        }
        this.onSetup = onEngineSetup;
        this.onError = onEngineErrors;
        Context contextInvoke = this.contextProvider.invoke();
        MFEMakeupEngine mFEMakeupEngine = new MFEMakeupEngine(contextInvoke, MFEMakeupEngine.Region.Europe, this);
        this.engine = mFEMakeupEngine;
        mFEMakeupEngine.loadResources(contextInvoke, new MFEMakeupEngine.MFEMakeupEngineLoadResourcesCallback() { // from class: oe0.a
            @Override // com.modiface.mfemakeupkit.MFEMakeupEngine.MFEMakeupEngineLoadResourcesCallback
            public final void onMFEMakeupFinishedLoadResources() {
                d.q();
            }
        });
        MFEMakeupEngine mFEMakeupEngine2 = this.engine;
        if (mFEMakeupEngine2 != null) {
            mFEMakeupEngine2.setMakeupRenderingParameters(new MFEMakeupRenderingParameters(false));
        }
        MFEMakeupEngine mFEMakeupEngine3 = this.engine;
        if (mFEMakeupEngine3 != null) {
            mFEMakeupEngine3.attachMakeupView(mainMakeupView);
        }
        splitMakeupView.setup(this.engine);
        if (photoUrl != null) {
            r(contextInvoke, photoUrl);
        } else {
            n(contextInvoke);
        }
        MFEMakeupEngine mFEMakeupEngine4 = this.engine;
        if (mFEMakeupEngine4 != null) {
            mFEMakeupEngine4.setMakeupLook(this.look);
        }
    }

    @Override // androidx.view.InterfaceC1403j
    public /* bridge */ void onDestroy(LifecycleOwner lifecycleOwner) {
        super.onDestroy(lifecycleOwner);
    }

    @Override // com.modiface.mfemakeupkit.MFEMakeupEngine.MFEMakeupEngineErrorCallback
    public void onMakeupEngineError(MFEMakeupEngine.ErrorSeverity severity, MFEMakeupEngine.ErrorType errorType, ArrayList<Throwable> errors) {
        s.i(severity, "severity");
        s.i(errorType, "errorType");
        s.i(errors, "errors");
        l<? super MFEMakeupEngine.ErrorType, j0> lVar = this.onError;
        if (lVar != null) {
            lVar.invoke(errorType);
        }
    }

    @Override // androidx.view.InterfaceC1403j
    public void onPause(LifecycleOwner owner) {
        s.i(owner, "owner");
        MFEMakeupEngine mFEMakeupEngine = this.engine;
        if (mFEMakeupEngine != null) {
            mFEMakeupEngine.onPause();
        }
    }

    @Override // androidx.view.InterfaceC1403j
    public void onResume(LifecycleOwner owner) {
        s.i(owner, "owner");
        MFEMakeupEngine mFEMakeupEngine = this.engine;
        if (mFEMakeupEngine != null) {
            mFEMakeupEngine.onResume(this.contextProvider.invoke());
        }
    }

    @Override // androidx.view.InterfaceC1403j
    public /* bridge */ void onStart(LifecycleOwner lifecycleOwner) {
        super.onStart(lifecycleOwner);
    }

    @Override // androidx.view.InterfaceC1403j
    public /* bridge */ void onStop(LifecycleOwner lifecycleOwner) {
        super.onStop(lifecycleOwner);
    }

    public final void s(MFEBeforeAfterMakeupView splitMakeupView, boolean showDefaultDivider, MFEBeforeAfterMakeupView.BeforeViewSide splitSide) {
        s.i(splitMakeupView, "splitMakeupView");
        if (showDefaultDivider) {
            splitMakeupView.setDividerWidth(o.a(2));
            splitMakeupView.setDividerColor(b7.a.d(splitMakeupView.getContext(), nl.kruidvat.voordeelkaart.R.color.colorModiFaceSplit));
        } else {
            splitMakeupView.setDividerWidth(0.0f);
        }
        if (splitSide != null) {
            this.splitSide = splitSide;
        }
        splitMakeupView.setBeforeViewSide(this.splitSide);
    }

    public final void x(MFEBeforeAfterMakeupView splitMakeupView, float progressRatio) {
        s.i(splitMakeupView, "splitMakeupView");
        lk0.a.INSTANCE.h("ModiFace").a("update split " + progressRatio, new Object[0]);
        int i11 = b.f57951a[this.splitSide.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                progressRatio = 1.0f - progressRatio;
            } else if (i11 != 3) {
                if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                progressRatio = 1.0f - progressRatio;
            }
        }
        splitMakeupView.setBeforeVisibleAmount(progressRatio);
    }

    /* JADX INFO: compiled from: ModifaceManager.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"oe0/d$e", "Lbo/c;", "Landroid/graphics/Bitmap;", "bitmap", "Lco/b;", "tr", "Ll30/j0;", "a", "(Landroid/graphics/Bitmap;Lco/b;)V", "Landroid/graphics/drawable/Drawable;", "placeholder", "f", "(Landroid/graphics/drawable/Drawable;)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e extends bo.c<Bitmap> {
        e() {
        }

        @Override // bo.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void d(Bitmap bitmap, co.b<? super Bitmap> tr2) {
            s.i(bitmap, "bitmap");
            d.this.u(bitmap);
        }

        @Override // bo.h
        public void f(Drawable placeholder) {
        }
    }
}
