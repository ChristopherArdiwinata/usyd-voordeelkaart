package q4;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.compose.ui.platform.r;
import androidx.compose.ui.platform.u2;
import androidx.compose.ui.platform.v2;
import androidx.view.InterfaceC1403j;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import f2.q;
import f2.t0;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l6.w;
import q4.b;
import u5.AccessibilityAction;
import u5.a0;
import u5.c0;
import u5.d0;
import u5.h0;
import u5.p;
import u5.x;
import u5.z;
import x5.TextLayoutInput;
import x5.TextLayoutResult;
import z30.l;

/* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u0090\u00012\u00020\u00012\u00020\u0002:\u0003[aWB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\fJ\u001d\u0010\"\u001a\u0004\u0018\u00010!*\u00020\r2\u0006\u0010 \u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010#J-\u0010&\u001a\u00020\n*\u00020\r2\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0$H\u0002¢\u0006\u0004\b&\u0010'J!\u0010*\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u00182\b\u0010)\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0018H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010\fJ\u001f\u00100\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010/\u001a\u00020\rH\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\n2\u0006\u0010/\u001a\u00020\rH\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\n2\u0006\u0010/\u001a\u00020\rH\u0002¢\u0006\u0004\b4\u00103J\u000f\u00105\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u0010\fJ\u000f\u00106\u001a\u00020\nH\u0002¢\u0006\u0004\b6\u0010\fJ\u000f\u00107\u001a\u00020\nH\u0002¢\u0006\u0004\b7\u0010\fJ\u0017\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\n2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b<\u0010;J\u0017\u0010?\u001a\u00020\n2\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\n2\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\bA\u0010@J\u0010\u0010B\u001a\u00020\nH\u0080@¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\nH\u0000¢\u0006\u0004\bD\u0010\fJ\u000f\u00109\u001a\u00020\nH\u0000¢\u0006\u0004\b9\u0010\fJ\u000f\u0010E\u001a\u00020\nH\u0000¢\u0006\u0004\bE\u0010\fJ\u000f\u0010F\u001a\u00020\nH\u0000¢\u0006\u0004\bF\u0010\fJ\u000f\u0010G\u001a\u00020\nH\u0000¢\u0006\u0004\bG\u0010\fJ/\u0010O\u001a\u00020\n2\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u00020J2\u000e\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010M0LH\u0001¢\u0006\u0004\bO\u0010PJ'\u0010U\u001a\u00020\n2\u0006\u0010Q\u001a\u00020\u00002\u000e\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010S0RH\u0001¢\u0006\u0004\bU\u0010VR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR*\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R*\u0010h\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\ba\u0010b\u0012\u0004\bg\u0010\f\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020j0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010kR\u0016\u0010o\u001a\u00020m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010nR\u0016\u0010s\u001a\u00020p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010w\u001a\u00020t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020\n0x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010yR\u001a\u0010\u007f\u001a\u00020{8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010|\u001a\u0004\b}\u0010~R-\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138@@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b7\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0005\b\u0083\u0001\u0010\u0017R\u0018\u0010\u0086\u0001\u001a\u00020m8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010nR\u001f\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b&\u0010\u0088\u0001R\u0019\u0010\u008b\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u008a\u0001R\u0017\u0010\u008c\u0001\u001a\u00020t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010vR\u0017\u0010\u008f\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b6\u0010\u008e\u0001R\u0017\u0010\u0092\u0001\u001a\u00020t8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0093\u0001"}, d2 = {"Lq4/b;", "Landroidx/lifecycle/j;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/compose/ui/platform/r;", "view", "Lkotlin/Function0;", "Lq4/j;", "onContentCaptureSession", "<init>", "(Landroidx/compose/ui/platform/r;Lz30/a;)V", "Ll30/j0;", "A", "()V", "Lu5/x;", "newNode", "Landroidx/compose/ui/platform/u2;", "oldNode", "z", "(Lu5/x;Landroidx/compose/ui/platform/u2;)V", "Lf2/q;", "Lu5/z;", "newSemanticsNodes", "i", "(Lf2/q;)V", "", "id", "", "newText", "B", "(ILjava/lang/String;)V", "G", "r", "index", "Lq5/f;", m20.a.f49006c, "(Lu5/x;I)Lq5/f;", "Lkotlin/Function2;", "action", "l", "(Lu5/x;Lz30/p;)V", "virtualId", "viewStructure", "e", "(ILq5/f;)V", "h", "(I)V", "q", "node", "E", "(ILu5/x;)V", "F", "(Lu5/x;)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "C", "o", "j", "Landroid/view/View;", "v", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onStart", "(Landroidx/lifecycle/LifecycleOwner;)V", "onStop", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", "x", "u", "s", "", "virtualIds", "", "supportedFormats", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "requestsCollector", "t", "([J[ILjava/util/function/Consumer;)V", "contentCaptureManager", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", "response", "y", "(Lq4/b;Landroid/util/LongSparseArray;)V", "a", "Landroidx/compose/ui/platform/r;", "n", "()Landroidx/compose/ui/platform/r;", "b", "Lz30/a;", "getOnContentCaptureSession", "()Lz30/a;", "setOnContentCaptureSession", "(Lz30/a;)V", "c", "Lq4/j;", "getContentCaptureSession$ui", "()Lq4/j;", "setContentCaptureSession$ui", "(Lq4/j;)V", "getContentCaptureSession$ui$annotations", "contentCaptureSession", "", "Lq4/g;", "Ljava/util/List;", "bufferedEvents", "", "J", "SendRecurringContentCaptureEventsIntervalMillis", "Lq4/b$b;", "f", "Lq4/b$b;", "translateStatus", "", "g", "Z", "currentSemanticsNodesInvalidated", "Lh70/g;", "Lh70/g;", "boundsUpdateChannel", "Landroid/os/Handler;", "Landroid/os/Handler;", "getHandler$ui", "()Landroid/os/Handler;", "handler", "Lf2/q;", "m", "()Lf2/q;", "setCurrentSemanticsNodes$ui", "currentSemanticsNodes", "k", "currentSemanticsNodesSnapshotTimestampMillis", "Lf2/j0;", "Lf2/j0;", "previousSemanticsNodes", "Landroidx/compose/ui/platform/u2;", "previousSemanticsRoot", "checkingForSemanticsChanges", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "contentCaptureChangeChecker", "p", "()Z", "isEnabled", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements InterfaceC1403j, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f62401q = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final r view;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private z30.a<? extends j> onContentCaptureSession;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private j contentCaptureSession;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private long currentSemanticsNodesSnapshotTimestampMillis;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private u2 previousSemanticsRoot;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean checkingForSemanticsChanges;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<ContentCaptureEvent> bufferedEvents = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long SendRecurringContentCaptureEventsIntervalMillis = 100;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private EnumC0967b translateStatus = EnumC0967b.SHOW_ORIGINAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean currentSemanticsNodesInvalidated = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final h70.g<j0> boundsUpdateChannel = h70.j.b(1, null, null, 6, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private q<z> currentSemanticsNodes = f2.r.b();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private f2.j0<u2> previousSemanticsNodes = f2.r.c();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Runnable contentCaptureChangeChecker = new Runnable() { // from class: q4.a
        @Override // java.lang.Runnable
        public final void run() {
            b.k(this.f62399a);
        }
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: q4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lq4/b$b;", "", "<init>", "(Ljava/lang/String;I)V", "SHOW_ORIGINAL", "SHOW_TRANSLATED", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class EnumC0967b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ EnumC0967b[] $VALUES;
        public static final EnumC0967b SHOW_ORIGINAL = new EnumC0967b("SHOW_ORIGINAL", 0);
        public static final EnumC0967b SHOW_TRANSLATED = new EnumC0967b("SHOW_TRANSLATED", 1);

        static {
            EnumC0967b[] enumC0967bArrA = a();
            $VALUES = enumC0967bArrA;
            $ENTRIES = r30.b.a(enumC0967bArrA);
        }

        private EnumC0967b(String str, int i11) {
        }

        private static final /* synthetic */ EnumC0967b[] a() {
            return new EnumC0967b[]{SHOW_ORIGINAL, SHOW_TRANSLATED};
        }

        public static EnumC0967b valueOf(String str) {
            return (EnumC0967b) Enum.valueOf(EnumC0967b.class, str);
        }

        public static EnumC0967b[] values() {
            return (EnumC0967b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u000b¨\u0006\u0016"}, d2 = {"Lq4/b$c;", "", "<init>", "()V", "Lq4/b;", "contentCaptureManager", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", "response", "Ll30/j0;", "b", "(Lq4/b;Landroid/util/LongSparseArray;)V", "", "virtualIds", "", "supportedFormats", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "requestsCollector", "c", "(Lq4/b;[J[ILjava/util/function/Consumer;)V", "d", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f62417a = new c();

        private c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final void b(b contentCaptureManager, LongSparseArray<ViewTranslationResponse> response) {
            TranslationResponseValue value;
            CharSequence text;
            z zVarB;
            x xVarB;
            AccessibilityAction accessibilityAction;
            l lVar;
            int size = response.size();
            for (int i11 = 0; i11 < size; i11++) {
                long jKeyAt = response.keyAt(i11);
                ViewTranslationResponse viewTranslationResponseA = q4.e.a(response.get(jKeyAt));
                if (viewTranslationResponseA != null && (value = viewTranslationResponseA.getValue("android:text")) != null && (text = value.getText()) != null && (zVarB = contentCaptureManager.m().b((int) jKeyAt)) != null && (xVarB = zVarB.getSemanticsNode()) != null && (accessibilityAction = (AccessibilityAction) u5.r.a(xVarB.getUnmergedConfig(), p.f75213a.B())) != null && (lVar = (l) accessibilityAction.a()) != null) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(b bVar, LongSparseArray longSparseArray) {
            f62417a.b(bVar, longSparseArray);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void c(q4.b r15, long[] r16, int[] r17, java.util.function.Consumer<android.view.translation.ViewTranslationRequest> r18) {
            /*
                r14 = this;
                r0 = r16
                int r1 = r0.length
                r2 = 0
            L4:
                if (r2 >= r1) goto L72
                r3 = r0[r2]
                f2.q r5 = r15.m()
                int r3 = (int) r3
                java.lang.Object r3 = r5.b(r3)
                u5.z r3 = (u5.z) r3
                if (r3 == 0) goto L6d
                u5.x r3 = r3.getSemanticsNode()
                if (r3 != 0) goto L1c
                goto L6d
            L1c:
                q4.d.a()
                androidx.compose.ui.platform.r r4 = r15.getView()
                android.view.autofill.AutofillId r4 = r4.getAutofillId()
                int r5 = r3.getId()
                long r5 = (long) r5
                android.view.translation.ViewTranslationRequest$Builder r4 = q4.c.a(r4, r5)
                u5.q r3 = r3.getUnmergedConfig()
                u5.d0 r5 = u5.d0.f75112a
                u5.h0 r5 = r5.K()
                java.lang.Object r3 = u5.r.a(r3, r5)
                r5 = r3
                java.util.List r5 = (java.util.List) r5
                if (r5 == 0) goto L6d
                r12 = 62
                r13 = 0
                java.lang.String r6 = "\n"
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                java.lang.String r3 = n6.b.e(r5, r6, r7, r8, r9, r10, r11, r12, r13)
                if (r3 == 0) goto L6d
                x5.e r5 = new x5.e
                r6 = 0
                r7 = 2
                r5.<init>(r3, r6, r7, r6)
                java.lang.String r3 = "android:text"
                android.view.translation.TranslationRequestValue r5 = android.view.translation.TranslationRequestValue.forText(r5)
                r4.setValue(r3, r5)
                android.view.translation.ViewTranslationRequest r3 = r4.build()
                r4 = r18
                r4.accept(r3)
                goto L6f
            L6d:
                r4 = r18
            L6f:
                int r2 = r2 + 1
                goto L4
            L72:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: q4.b.c.c(q4.b, long[], int[], java.util.function.Consumer):void");
        }

        public final void d(final b contentCaptureManager, final LongSparseArray<ViewTranslationResponse> response) {
            if (Build.VERSION.SDK_INT < 31) {
                return;
            }
            if (s.e(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                b(contentCaptureManager, response);
            } else {
                contentCaptureManager.getView().post(new Runnable() { // from class: q4.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.c.e(contentCaptureManager, response);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f62418a;

        static {
            int[] iArr = new int[q4.h.values().length];
            try {
                iArr[q4.h.VIEW_APPEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q4.h.VIEW_DISAPPEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f62418a = iArr;
        }
    }

    /* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.contentcapture.AndroidContentCaptureManager", f = "AndroidContentCaptureManager.android.kt", l = {187, 196}, m = "boundsUpdatesEventLoop$ui", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f62420b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f62422d;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f62420b = obj;
            this.f62422d |= Integer.MIN_VALUE;
            return b.this.d(this);
        }
    }

    /* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu5/x;", "it", "", "a", "(Lu5/x;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class f extends u implements l<x, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f62423b = new f();

        f() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(x xVar) {
            return Boolean.valueOf(a0.a(xVar));
        }
    }

    /* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "index", "Lu5/x;", "child", "Ll30/j0;", "a", "(ILu5/x;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends u implements z30.p<Integer, x, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u2 f62424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f62425c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(u2 u2Var, b bVar) {
            super(2);
            this.f62424b = u2Var;
            this.f62425c = bVar;
        }

        public final void a(int i11, x xVar) {
            if (this.f62424b.getChildren().a(xVar.getId())) {
                return;
            }
            this.f62425c.E(i11, xVar);
            this.f62425c.r();
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(Integer num, x xVar) {
            a(num.intValue(), xVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "i", "Lu5/x;", "child", "Ll30/j0;", "a", "(ILu5/x;)V"}, k = 3, mv = {2, 0, 0})
    static final class h extends u implements z30.p<Integer, x, j0> {
        h() {
            super(2);
        }

        public final void a(int i11, x xVar) {
            b.this.E(i11, xVar);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(Integer num, x xVar) {
            a(num.intValue(), xVar);
            return j0.f45804a;
        }
    }

    public b(r rVar, z30.a<? extends j> aVar) {
        this.view = rVar;
        this.onContentCaptureSession = aVar;
        this.previousSemanticsRoot = new u2(rVar.getSemanticsOwner().d(), f2.r.b());
    }

    private final void A() {
        f2.j0<u2> j0Var = this.previousSemanticsNodes;
        int[] iArr = j0Var.keys;
        long[] jArr = j0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        int i14 = iArr[(i11 << 3) + i13];
                        if (!m().a(i14)) {
                            h(i14);
                            r();
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    private final void B(int id2, String newText) {
        j jVar;
        if (Build.VERSION.SDK_INT >= 29 && (jVar = this.contentCaptureSession) != null) {
            AutofillId autofillIdD = jVar.d(id2);
            if (autofillIdD != null) {
                jVar.e(autofillIdD, newText);
            } else {
                k5.a.d("Invalid content capture ID");
                throw new KotlinNothingValueException();
            }
        }
    }

    private final void C() {
        AccessibilityAction accessibilityAction;
        l lVar;
        q<z> qVarM = m();
        Object[] objArr = qVarM.values;
        long[] jArr = qVarM.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        u5.q qVarY = ((z) objArr[(i11 << 3) + i13]).getSemanticsNode().getUnmergedConfig();
                        if (s.e(u5.r.a(qVarY, d0.f75112a.w()), Boolean.FALSE) && (accessibilityAction = (AccessibilityAction) u5.r.a(qVarY, p.f75213a.C())) != null && (lVar = (l) accessibilityAction.a()) != null) {
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    private final q5.f D(x xVar, int i11) {
        q5.b bVarA;
        AutofillId autofillIdA;
        String strE;
        j jVar = this.contentCaptureSession;
        if (jVar == null || Build.VERSION.SDK_INT < 29 || (bVarA = q5.e.a(this.view)) == null) {
            return null;
        }
        if (xVar.t() != null) {
            autofillIdA = jVar.d(r4.getId());
            if (autofillIdA == null) {
                return null;
            }
        } else {
            autofillIdA = bVarA.a();
        }
        q5.f fVarA = jVar.a(autofillIdA, xVar.getId());
        if (fVarA == null) {
            return null;
        }
        u5.q qVarY = xVar.getUnmergedConfig();
        d0 d0Var = d0.f75112a;
        if (qVarY.d(d0Var.C())) {
            return null;
        }
        Bundle bundleA = fVarA.a();
        if (bundleA != null) {
            bundleA.putLong("android.view.contentcapture.EventTimestamp", this.currentSemanticsNodesSnapshotTimestampMillis);
            bundleA.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i11);
        }
        String str = (String) u5.r.a(qVarY, d0Var.J());
        if (str != null) {
            fVarA.e(xVar.getId(), null, null, str);
        }
        if (((Boolean) u5.r.a(qVarY, d0Var.x())) != null) {
            fVarA.b("android.widget.ViewGroup");
        }
        List list = (List) u5.r.a(qVarY, d0Var.K());
        if (list != null) {
            fVarA.b("android.widget.TextView");
            fVarA.f(n6.b.e(list, "\n", null, null, 0, null, null, 62, null));
        }
        x5.e eVar = (x5.e) u5.r.a(qVarY, d0Var.g());
        if (eVar != null) {
            fVarA.b("android.widget.EditText");
            fVarA.f(eVar);
        }
        List list2 = (List) u5.r.a(qVarY, d0Var.d());
        if (list2 != null) {
            fVarA.c(n6.b.e(list2, "\n", null, null, 0, null, null, 62, null));
        }
        u5.l lVar = (u5.l) u5.r.a(qVarY, d0Var.E());
        if (lVar != null && (strE = v2.e(lVar.getValue())) != null) {
            fVarA.b(strE);
        }
        TextLayoutResult s3VarC = v2.c(qVarY);
        if (s3VarC != null) {
            TextLayoutInput r3VarL = s3VarC.getLayoutInput();
            fVarA.g(w.h(r3VarL.getStyle().l()) * r3VarL.getDensity().getDensity() * r3VarL.getDensity().getFontScale(), 0, 0, 0);
        }
        u4.g gVarJ = xVar.j();
        fVarA.d((int) gVarJ.getLeft(), (int) gVarJ.getTop(), 0, 0, (int) (gVarJ.getRight() - gVarJ.getLeft()), (int) (gVarJ.getBottom() - gVarJ.getTop()));
        return fVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(int index, x node) {
        if (p()) {
            H(node);
            e(node.getId(), D(node, index));
            l(node, new h());
        }
    }

    private final void F(x node) {
        if (p()) {
            h(node.getId());
            List<x> listV = node.v();
            int size = listV.size();
            for (int i11 = 0; i11 < size; i11++) {
                F(listV.get(i11));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void G() {
        /*
            r16 = this;
            r0 = r16
            f2.j0<androidx.compose.ui.platform.u2> r1 = r0.previousSemanticsNodes
            r1.g()
            f2.q r1 = r0.m()
            int[] r2 = r1.keys
            java.lang.Object[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L62
            r6 = 0
        L17:
            r7 = r1[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L5d
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = 0
        L31:
            if (r11 >= r9) goto L5b
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L57
            int r12 = r6 << 3
            int r12 = r12 + r11
            r13 = r2[r12]
            r12 = r3[r12]
            u5.z r12 = (u5.z) r12
            f2.j0<androidx.compose.ui.platform.u2> r14 = r0.previousSemanticsNodes
            androidx.compose.ui.platform.u2 r15 = new androidx.compose.ui.platform.u2
            u5.x r12 = r12.getSemanticsNode()
            f2.q r5 = r0.m()
            r15.<init>(r12, r5)
            r14.r(r13, r15)
        L57:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L31
        L5b:
            if (r9 != r10) goto L62
        L5d:
            if (r6 == r4) goto L62
            int r6 = r6 + 1
            goto L17
        L62:
            androidx.compose.ui.platform.u2 r1 = new androidx.compose.ui.platform.u2
            androidx.compose.ui.platform.r r2 = r0.view
            u5.b0 r2 = r2.getSemanticsOwner()
            u5.x r2 = r2.d()
            f2.q r3 = r0.m()
            r1.<init>(r2, r3)
            r0.previousSemanticsRoot = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q4.b.G():void");
    }

    private final void H(x node) {
        AccessibilityAction accessibilityAction;
        l lVar;
        l lVar2;
        u5.q qVarY = node.getUnmergedConfig();
        Boolean bool = (Boolean) u5.r.a(qVarY, d0.f75112a.w());
        if (this.translateStatus == EnumC0967b.SHOW_ORIGINAL && s.e(bool, Boolean.TRUE)) {
            AccessibilityAction accessibilityAction2 = (AccessibilityAction) u5.r.a(qVarY, p.f75213a.C());
            if (accessibilityAction2 == null || (lVar2 = (l) accessibilityAction2.a()) == null) {
                return;
            }
            return;
        }
        if (this.translateStatus != EnumC0967b.SHOW_TRANSLATED || !s.e(bool, Boolean.FALSE) || (accessibilityAction = (AccessibilityAction) u5.r.a(qVarY, p.f75213a.C())) == null || (lVar = (l) accessibilityAction.a()) == null) {
            return;
        }
    }

    private final void e(int virtualId, q5.f viewStructure) {
        if (viewStructure == null) {
            return;
        }
        this.bufferedEvents.add(new ContentCaptureEvent(virtualId, this.currentSemanticsNodesSnapshotTimestampMillis, q4.h.VIEW_APPEAR, viewStructure));
    }

    private final void h(int virtualId) {
        this.bufferedEvents.add(new ContentCaptureEvent(virtualId, this.currentSemanticsNodesSnapshotTimestampMillis, q4.h.VIEW_DISAPPEAR, null));
    }

    private final void i(q<z> newSemanticsNodes) {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j11;
        char c11;
        long j12;
        int i11;
        x xVar;
        int i12;
        x xVar2;
        long j13;
        int i13;
        long[] jArr3;
        q<z> qVar = newSemanticsNodes;
        int[] iArr3 = qVar.keys;
        long[] jArr4 = qVar.metadata;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            long j14 = jArr4[i14];
            char c12 = 7;
            long j15 = -9187201950435737472L;
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8;
                int i16 = 8 - ((~(i14 - length)) >>> 31);
                int i17 = 0;
                while (i17 < i16) {
                    if ((j14 & 255) < 128) {
                        int i18 = iArr3[(i14 << 3) + i17];
                        c11 = c12;
                        u2 u2VarB = this.previousSemanticsNodes.b(i18);
                        z zVarB = qVar.b(i18);
                        x xVarB = zVarB != null ? zVarB.getSemanticsNode() : null;
                        if (xVarB == null) {
                            k5.a.d("no value for specified key");
                            throw new KotlinNothingValueException();
                        }
                        if (u2VarB == null) {
                            t0<h0<?>, Object> t0VarN = xVarB.getUnmergedConfig().n();
                            j12 = j15;
                            Object[] objArr = t0VarN.keys;
                            long[] jArr5 = t0VarN.metadata;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                int i19 = 0;
                                int i21 = i15;
                                while (true) {
                                    long j16 = jArr5[i19];
                                    iArr2 = iArr3;
                                    if ((((~j16) << c11) & j16 & j12) != j12) {
                                        int i22 = 8 - ((~(i19 - length2)) >>> 31);
                                        int i23 = 0;
                                        while (i23 < i22) {
                                            if ((j16 & 255) < 128) {
                                                i13 = i23;
                                                h0 h0Var = (h0) objArr[(i19 << 3) + i23];
                                                d0 d0Var = d0.f75112a;
                                                jArr3 = jArr4;
                                                if (s.e(h0Var, d0Var.K())) {
                                                    List list = (List) u5.r.a(xVarB.getUnmergedConfig(), d0Var.K());
                                                    B(xVarB.getId(), String.valueOf(list != null ? (x5.e) kotlin.collections.u.u0(list) : null));
                                                }
                                            } else {
                                                i13 = i23;
                                                jArr3 = jArr4;
                                            }
                                            j16 >>= i21;
                                            i23 = i13 + 1;
                                            jArr4 = jArr3;
                                        }
                                        jArr2 = jArr4;
                                        if (i22 != i21) {
                                            break;
                                        }
                                    } else {
                                        jArr2 = jArr4;
                                    }
                                    if (i19 == length2) {
                                        break;
                                    }
                                    i19++;
                                    iArr3 = iArr2;
                                    jArr4 = jArr2;
                                    i21 = 8;
                                }
                            } else {
                                iArr2 = iArr3;
                                jArr2 = jArr4;
                            }
                        } else {
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            j12 = j15;
                            t0<h0<?>, Object> t0VarN2 = xVarB.getUnmergedConfig().n();
                            Object[] objArr2 = t0VarN2.keys;
                            long[] jArr6 = t0VarN2.metadata;
                            int length3 = jArr6.length - 2;
                            if (length3 >= 0) {
                                int i24 = 0;
                                while (true) {
                                    long j17 = jArr6[i24];
                                    long[] jArr7 = jArr6;
                                    Object[] objArr3 = objArr2;
                                    if ((((~j17) << c11) & j17 & j12) != j12) {
                                        int i25 = 8 - ((~(i24 - length3)) >>> 31);
                                        int i26 = 0;
                                        while (i26 < i25) {
                                            if ((j17 & 255) < 128) {
                                                i12 = i26;
                                                h0 h0Var2 = (h0) objArr3[(i24 << 3) + i26];
                                                d0 d0Var2 = d0.f75112a;
                                                xVar2 = xVarB;
                                                if (s.e(h0Var2, d0Var2.K())) {
                                                    List list2 = (List) u5.r.a(u2VarB.getUnmergedConfig(), d0Var2.K());
                                                    x5.e eVar = list2 != null ? (x5.e) kotlin.collections.u.u0(list2) : null;
                                                    j13 = j14;
                                                    List list3 = (List) u5.r.a(xVar2.getUnmergedConfig(), d0Var2.K());
                                                    x5.e eVar2 = list3 != null ? (x5.e) kotlin.collections.u.u0(list3) : null;
                                                    if (!s.e(eVar, eVar2)) {
                                                        B(xVar2.getId(), String.valueOf(eVar2));
                                                    }
                                                }
                                                j17 >>= 8;
                                                i26 = i12 + 1;
                                                xVarB = xVar2;
                                                j14 = j13;
                                            } else {
                                                i12 = i26;
                                                xVar2 = xVarB;
                                            }
                                            j13 = j14;
                                            j17 >>= 8;
                                            i26 = i12 + 1;
                                            xVarB = xVar2;
                                            j14 = j13;
                                        }
                                        xVar = xVarB;
                                        j11 = j14;
                                        if (i25 != 8) {
                                            break;
                                        }
                                    } else {
                                        xVar = xVarB;
                                        j11 = j14;
                                    }
                                    if (i24 == length3) {
                                        break;
                                    }
                                    i24++;
                                    objArr2 = objArr3;
                                    jArr6 = jArr7;
                                    xVarB = xVar;
                                    j14 = j11;
                                }
                            }
                            i11 = 8;
                        }
                        j11 = j14;
                        i11 = 8;
                    } else {
                        iArr2 = iArr3;
                        jArr2 = jArr4;
                        j11 = j14;
                        c11 = c12;
                        j12 = j15;
                        i11 = i15;
                    }
                    j14 = j11 >> i11;
                    i17++;
                    qVar = newSemanticsNodes;
                    i15 = i11;
                    c12 = c11;
                    j15 = j12;
                    iArr3 = iArr2;
                    jArr4 = jArr2;
                }
                iArr = iArr3;
                jArr = jArr4;
                if (i16 != i15) {
                    return;
                }
            } else {
                iArr = iArr3;
                jArr = jArr4;
            }
            if (i14 == length) {
                return;
            }
            i14++;
            qVar = newSemanticsNodes;
            iArr3 = iArr;
            jArr4 = jArr;
        }
    }

    private final void j() {
        AccessibilityAction accessibilityAction;
        z30.a aVar;
        q<z> qVarM = m();
        Object[] objArr = qVarM.values;
        long[] jArr = qVarM.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        u5.q qVarY = ((z) objArr[(i11 << 3) + i13]).getSemanticsNode().getUnmergedConfig();
                        if (u5.r.a(qVarY, d0.f75112a.w()) != null && (accessibilityAction = (AccessibilityAction) u5.r.a(qVarY, p.f75213a.a())) != null && (aVar = (z30.a) accessibilityAction.a()) != null) {
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        throw r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(q4.b r4) {
        /*
            boolean r0 = r4.p()
            if (r0 != 0) goto L7
            return
        L7:
            java.lang.String r0 = "ContentCapture:changeChecker"
            android.os.Trace.beginSection(r0)
            androidx.compose.ui.platform.r r0 = r4.view     // Catch: java.lang.Throwable -> L45
            r1 = 1
            r2 = 0
            r3 = 0
            n5.q1.D(r0, r3, r1, r2)     // Catch: java.lang.Throwable -> L45
            r4.A()     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = "ContentCapture:sendAppearEvents"
            android.os.Trace.beginSection(r0)     // Catch: java.lang.Throwable -> L45
            androidx.compose.ui.platform.r r0 = r4.view     // Catch: java.lang.Throwable -> L40
            u5.b0 r0 = r0.getSemanticsOwner()     // Catch: java.lang.Throwable -> L40
            u5.x r0 = r0.d()     // Catch: java.lang.Throwable -> L40
            androidx.compose.ui.platform.u2 r1 = r4.previousSemanticsRoot     // Catch: java.lang.Throwable -> L40
            r4.z(r0, r1)     // Catch: java.lang.Throwable -> L40
            l30.j0 r0 = l30.j0.f45804a     // Catch: java.lang.Throwable -> L40
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L45
            f2.q r0 = r4.m()     // Catch: java.lang.Throwable -> L45
            r4.i(r0)     // Catch: java.lang.Throwable -> L45
            r4.G()     // Catch: java.lang.Throwable -> L45
            r4.checkingForSemanticsChanges = r3     // Catch: java.lang.Throwable -> L45
            android.os.Trace.endSection()
            return
        L40:
            r4 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L45
            throw r4     // Catch: java.lang.Throwable -> L45
        L45:
            r4 = move-exception
            android.os.Trace.endSection()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: q4.b.k(q4.b):void");
    }

    private final void l(x xVar, z30.p<? super Integer, ? super x, j0> pVar) {
        List<x> listV = xVar.v();
        int size = listV.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            x xVar2 = listV.get(i12);
            if (m().a(xVar2.getId())) {
                pVar.invoke(Integer.valueOf(i11), xVar2);
                i11++;
            }
        }
    }

    private final void o() {
        AccessibilityAction accessibilityAction;
        l lVar;
        q<z> qVarM = m();
        Object[] objArr = qVarM.values;
        long[] jArr = qVarM.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        u5.q qVarY = ((z) objArr[(i11 << 3) + i13]).getSemanticsNode().getUnmergedConfig();
                        if (s.e(u5.r.a(qVarY, d0.f75112a.w()), Boolean.TRUE) && (accessibilityAction = (AccessibilityAction) u5.r.a(qVarY, p.f75213a.C())) != null && (lVar = (l) accessibilityAction.a()) != null) {
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    private final void q() {
        j jVar = this.contentCaptureSession;
        if (jVar == null || Build.VERSION.SDK_INT < 29 || this.bufferedEvents.isEmpty()) {
            return;
        }
        List<ContentCaptureEvent> list = this.bufferedEvents;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            ContentCaptureEvent gVar = list.get(i11);
            int i12 = d.f62418a[gVar.getType().ordinal()];
            if (i12 == 1) {
                q5.f fVarB = gVar.getStructureCompat();
                if (fVarB != null) {
                    jVar.c(fVarB.h());
                }
            } else {
                if (i12 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                AutofillId autofillIdD = jVar.d(gVar.getId());
                if (autofillIdD != null) {
                    jVar.b(autofillIdD);
                }
            }
        }
        jVar.flush();
        this.bufferedEvents.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        this.boundsUpdateChannel.a(j0.f45804a);
    }

    private final void z(x newNode, u2 oldNode) {
        l(newNode, new g(oldNode, this));
        List<x> listV = newNode.v();
        int size = listV.size();
        for (int i11 = 0; i11 < size; i11++) {
            x xVar = listV.get(i11);
            if (m().a(xVar.getId()) && this.previousSemanticsNodes.a(xVar.getId())) {
                u2 u2VarB = this.previousSemanticsNodes.b(xVar.getId());
                if (u2VarB == null) {
                    k5.a.d("node not present in pruned tree before this change");
                    throw new KotlinNothingValueException();
                }
                z(xVar, u2VarB);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
    
        if (f70.y0.b(r5, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0083 -> B:13:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation<? super l30.j0> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof q4.b.e
            if (r0 == 0) goto L13
            r0 = r9
            q4.b$e r0 = (q4.b.e) r0
            int r1 = r0.f62422d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f62422d = r1
            goto L18
        L13:
            q4.b$e r0 = new q4.b$e
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f62420b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f62422d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r2 = r0.f62419a
            h70.i r2 = (h70.i) r2
            l30.v.b(r9)
        L2f:
            r9 = r2
            goto L4a
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L39:
            java.lang.Object r2 = r0.f62419a
            h70.i r2 = (h70.i) r2
            l30.v.b(r9)
            goto L58
        L41:
            l30.v.b(r9)
            h70.g<l30.j0> r9 = r8.boundsUpdateChannel
            h70.i r9 = r9.iterator()
        L4a:
            r0.f62419a = r9
            r0.f62422d = r4
            java.lang.Object r2 = r9.a(r0)
            if (r2 != r1) goto L55
            goto L85
        L55:
            r7 = r2
            r2 = r9
            r9 = r7
        L58:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L86
            r2.next()
            boolean r9 = r8.p()
            if (r9 == 0) goto L6c
            r8.q()
        L6c:
            boolean r9 = r8.checkingForSemanticsChanges
            if (r9 != 0) goto L79
            r8.checkingForSemanticsChanges = r4
            android.os.Handler r9 = r8.handler
            java.lang.Runnable r5 = r8.contentCaptureChangeChecker
            r9.post(r5)
        L79:
            long r5 = r8.SendRecurringContentCaptureEventsIntervalMillis
            r0.f62419a = r2
            r0.f62422d = r3
            java.lang.Object r9 = f70.y0.b(r5, r0)
            if (r9 != r1) goto L2f
        L85:
            return r1
        L86:
            l30.j0 r9 = l30.j0.f45804a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: q4.b.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final q<z> m() {
        if (this.currentSemanticsNodesInvalidated) {
            this.currentSemanticsNodesInvalidated = false;
            this.currentSemanticsNodes = c0.a(this.view.getSemanticsOwner(), -1, f.f62423b);
            this.currentSemanticsNodesSnapshotTimestampMillis = System.currentTimeMillis();
        }
        return this.currentSemanticsNodes;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final r getView() {
        return this.view;
    }

    @Override // androidx.view.InterfaceC1403j
    public void onStart(LifecycleOwner owner) {
        this.contentCaptureSession = this.onContentCaptureSession.invoke();
        E(-1, this.view.getSemanticsOwner().d());
        q();
    }

    @Override // androidx.view.InterfaceC1403j
    public void onStop(LifecycleOwner owner) {
        F(this.view.getSemanticsOwner().d());
        q();
        this.contentCaptureSession = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v11) {
        this.handler.removeCallbacks(this.contentCaptureChangeChecker);
        this.contentCaptureSession = null;
    }

    public final boolean p() {
        return i.INSTANCE.a() && this.contentCaptureSession != null;
    }

    public final void s() {
        this.translateStatus = EnumC0967b.SHOW_ORIGINAL;
        j();
    }

    public final void t(long[] virtualIds, int[] supportedFormats, Consumer<ViewTranslationRequest> requestsCollector) {
        c.f62417a.c(this, virtualIds, supportedFormats, requestsCollector);
    }

    public final void u() {
        this.translateStatus = EnumC0967b.SHOW_ORIGINAL;
        o();
    }

    public final void v() {
        this.currentSemanticsNodesInvalidated = true;
        if (p()) {
            r();
        }
    }

    public final void w() {
        this.currentSemanticsNodesInvalidated = true;
        if (!p() || this.checkingForSemanticsChanges) {
            return;
        }
        this.checkingForSemanticsChanges = true;
        this.handler.post(this.contentCaptureChangeChecker);
    }

    public final void x() {
        this.translateStatus = EnumC0967b.SHOW_TRANSLATED;
        C();
    }

    public final void y(b contentCaptureManager, LongSparseArray<ViewTranslationResponse> response) {
        c.f62417a.d(contentCaptureManager, response);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v11) {
    }
}
