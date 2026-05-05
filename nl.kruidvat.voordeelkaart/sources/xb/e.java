package xb;

import android.os.Trace;
import com.adyen.threeds2.R;
import f70.b2;
import f70.o0;
import i70.a0;
import i70.b0;
import i70.h0;
import i70.p0;
import i70.r0;
import kotlin.C3886n5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC3836g4;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import lc.ErrorResult;
import lc.ImageRequest;
import lc.SuccessResult;
import v4.s1;
import xb.e;

/* JADX INFO: compiled from: AsyncImagePainter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0003$& B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0010*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u0007*\u00020\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\tJ\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\tJ\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\tJ\r\u0010)\u001a\u00020\u0007¢\u0006\u0004\b)\u0010\tR/\u00100\u001a\u0004\u0018\u00010\u00012\b\u0010*\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010.R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R(\u0010=\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u0001078\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010?R$\u0010E\u001a\u00020\u00182\u0006\u00108\u001a\u00020\u00188\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR.\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100N8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bB\u0010SR0\u0010X\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010N8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bU\u0010P\u001a\u0004\bV\u0010R\"\u0004\bW\u0010SR\"\u0010`\u001a\u00020Y8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010g\u001a\u00020a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bb\u0010K\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR$\u0010n\u001a\u0004\u0018\u00010h8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR.\u0010s\u001a\u0004\u0018\u00010\u00032\b\u00108\u001a\u0004\u0018\u00010\u00038\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010\u0006R\u001a\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00030t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010uR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030w8\u0006¢\u0006\f\n\u0004\bC\u0010x\u001a\u0004\by\u0010zR\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00100t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010uR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100w8\u0006¢\u0006\f\n\u0004\bW\u0010x\u001a\u0004\bb\u0010zR\u0014\u0010}\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010|¨\u0006~"}, d2 = {"Lxb/e;", "Lz4/c;", "Lz3/g4;", "Lxb/e$b;", "input", "<init>", "(Lxb/e$b;)V", "Ll30/j0;", "y", "()V", "Llc/f;", "request", "", "isPreview", "M", "(Llc/f;Z)Llc/f;", "Lxb/e$c;", "state", "N", "(Lxb/e$c;)V", "Llc/i;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Llc/i;)Lxb/e$c;", "Li70/g;", "Lu4/k;", "z", "()Li70/g;", "Lx4/f;", "m", "(Lx4/f;)V", "", "alpha", "a", "(F)Z", "Lv4/s1;", "colorFilter", "b", "(Lv4/s1;)Z", "c", "h", "d", "A", "<set-?>", "Lz3/i2;", "u", "()Lz4/c;", "F", "(Lz4/c;)V", "painter", "i", "j", "Lv4/s1;", "k", "Z", "isRemembered", "Lf70/b2;", "value", "l", "Lf70/b2;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Lf70/b2;)V", "rememberJob", "Li70/a0;", "Li70/a0;", "drawSizeFlow", "n", "J", "C", "(J)V", "drawSize", "Lf70/o0;", "o", "Lf70/o0;", "w", "()Lf70/o0;", "I", "(Lf70/o0;)V", "scope", "Lkotlin/Function1;", "p", "Lz30/l;", "getTransform$coil_compose_core_release", "()Lz30/l;", "(Lz30/l;)V", "transform", "q", "getOnState$coil_compose_core_release", "E", "onState", "Ll5/l;", "r", "Ll5/l;", "getContentScale$coil_compose_core_release", "()Ll5/l;", "B", "(Ll5/l;)V", "contentScale", "Lv4/y2;", "x", "t", "()I", m20.a.f49006c, "(I)V", "filterQuality", "Lxb/h;", "Lxb/h;", "v", "()Lxb/h;", "G", "(Lxb/h;)V", "previewHandler", "Lxb/e$b;", "get_input$coil_compose_core_release", "()Lxb/e$b;", "K", "_input", "Li70/b0;", "Li70/b0;", "inputFlow", "Li70/p0;", "Li70/p0;", "getInput", "()Li70/p0;", "stateFlow", "()J", "intrinsicSize", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e extends z4.c implements InterfaceC3836g4 {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final z30.l<c, c> H = new z30.l() { // from class: xb.d
        @Override // z30.l
        public final Object invoke(Object obj) {
            return e.o((e.c) obj);
        }
    };

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private Input _input;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final b0<Input> inputFlow;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final p0<Input> input;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final b0<c> stateFlow;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final p0<c> state;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private s1 colorFilter;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isRemembered;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private b2 rememberJob;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private a0<u4.k> drawSizeFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public o0 scope;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super c, j0> onState;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private h previewHandler;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 painter = C3886n5.e(null, null, 2, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private float alpha = 1.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private long drawSize = u4.k.INSTANCE.a();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super c, ? extends c> transform = H;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2414l contentScale = InterfaceC2414l.INSTANCE.e();

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int filterQuality = x4.f.INSTANCE.b();

    /* JADX INFO: renamed from: xb.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AsyncImagePainter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lxb/e$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Lxb/e$c;", "DefaultTransform", "Lz30/l;", "a", "()Lz30/l;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final z30.l<c, c> a() {
            return e.H;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: xb.e$b, reason: from toString */
    /* JADX INFO: compiled from: AsyncImagePainter.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lxb/e$b;", "", "Lwb/s;", "imageLoader", "Llc/f;", "request", "Lxb/c;", "modelEqualityDelegate", "<init>", "(Lwb/s;Llc/f;Lxb/c;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lwb/s;", "()Lwb/s;", "b", "Llc/f;", "()Llc/f;", "c", "Lxb/c;", "getModelEqualityDelegate", "()Lxb/c;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Input {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final wb.s imageLoader;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final ImageRequest request;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final xb.c modelEqualityDelegate;

        public Input(wb.s sVar, ImageRequest imageRequest, xb.c cVar) {
            this.imageLoader = sVar;
            this.request = imageRequest;
            this.modelEqualityDelegate = cVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final wb.s getImageLoader() {
            return this.imageLoader;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ImageRequest getRequest() {
            return this.request;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return kotlin.jvm.internal.s.e(this.imageLoader, input.imageLoader) && kotlin.jvm.internal.s.e(this.modelEqualityDelegate, input.modelEqualityDelegate) && this.modelEqualityDelegate.equals(this.request, input.request);
        }

        public int hashCode() {
            return (((this.imageLoader.hashCode() * 31) + this.modelEqualityDelegate.hashCode()) * 31) + this.modelEqualityDelegate.hashCode(this.request);
        }

        public String toString() {
            return "Input(imageLoader=" + this.imageLoader + ", request=" + this.request + ", modelEqualityDelegate=" + this.modelEqualityDelegate + ")";
        }
    }

    /* JADX INFO: compiled from: AsyncImagePainter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0006\u0003\u0007\bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0001\u0004\t\n\u000b\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lxb/e$c;", "", "Lz4/c;", "c", "()Lz4/c;", "painter", "a", "d", "b", "Lxb/e$c$a;", "Lxb/e$c$b;", "Lxb/e$c$c;", "Lxb/e$c$d;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface c {

        /* JADX INFO: compiled from: AsyncImagePainter.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lxb/e$c$a;", "Lxb/e$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lz4/c;", "c", "()Lz4/c;", "painter", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class a implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f86529a = new a();

            private a() {
            }

            @Override // xb.e.c
            /* JADX INFO: renamed from: c */
            public z4.c getPainter() {
                return null;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1625786264;
            }

            public String toString() {
                return "Empty";
            }
        }

        /* JADX INFO: renamed from: xb.e$c$b, reason: from toString */
        /* JADX INFO: compiled from: AsyncImagePainter.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lxb/e$c$b;", "Lxb/e$c;", "Lz4/c;", "painter", "Llc/e;", "result", "<init>", "(Lz4/c;Llc/e;)V", "a", "(Lz4/c;Llc/e;)Lxb/e$c$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lz4/c;", "c", "()Lz4/c;", "b", "Llc/e;", "d", "()Llc/e;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class Error implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final z4.c painter;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            private final ErrorResult result;

            public Error(z4.c cVar, ErrorResult errorResult) {
                this.painter = cVar;
                this.result = errorResult;
            }

            public static /* synthetic */ Error b(Error error, z4.c cVar, ErrorResult errorResult, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    cVar = error.painter;
                }
                if ((i11 & 2) != 0) {
                    errorResult = error.result;
                }
                return error.a(cVar, errorResult);
            }

            public final Error a(z4.c painter, ErrorResult result) {
                return new Error(painter, result);
            }

            @Override // xb.e.c
            /* JADX INFO: renamed from: c, reason: from getter */
            public z4.c getPainter() {
                return this.painter;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final ErrorResult getResult() {
                return this.result;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return kotlin.jvm.internal.s.e(this.painter, error.painter) && kotlin.jvm.internal.s.e(this.result, error.result);
            }

            public int hashCode() {
                z4.c cVar = this.painter;
                return ((cVar == null ? 0 : cVar.hashCode()) * 31) + this.result.hashCode();
            }

            public String toString() {
                return "Error(painter=" + this.painter + ", result=" + this.result + ")";
            }
        }

        /* JADX INFO: renamed from: xb.e$c$c, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: AsyncImagePainter.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lxb/e$c$c;", "Lxb/e$c;", "Lz4/c;", "painter", "<init>", "(Lz4/c;)V", "a", "(Lz4/c;)Lxb/e$c$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lz4/c;", "c", "()Lz4/c;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class Loading implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final z4.c painter;

            public Loading(z4.c cVar) {
                this.painter = cVar;
            }

            public final Loading a(z4.c painter) {
                return new Loading(painter);
            }

            @Override // xb.e.c
            /* JADX INFO: renamed from: c, reason: from getter */
            public z4.c getPainter() {
                return this.painter;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && kotlin.jvm.internal.s.e(this.painter, ((Loading) other).painter);
            }

            public int hashCode() {
                z4.c cVar = this.painter;
                if (cVar == null) {
                    return 0;
                }
                return cVar.hashCode();
            }

            public String toString() {
                return "Loading(painter=" + this.painter + ")";
            }
        }

        /* JADX INFO: renamed from: xb.e$c$d, reason: from toString */
        /* JADX INFO: compiled from: AsyncImagePainter.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, d2 = {"Lxb/e$c$d;", "Lxb/e$c;", "Lz4/c;", "painter", "Llc/q;", "result", "<init>", "(Lz4/c;Llc/q;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lz4/c;", "c", "()Lz4/c;", "b", "Llc/q;", "()Llc/q;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class Success implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final z4.c painter;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            private final SuccessResult result;

            public Success(z4.c cVar, SuccessResult successResult) {
                this.painter = cVar;
                this.result = successResult;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final SuccessResult getResult() {
                return this.result;
            }

            @Override // xb.e.c
            /* JADX INFO: renamed from: c, reason: from getter */
            public z4.c getPainter() {
                return this.painter;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return kotlin.jvm.internal.s.e(this.painter, success.painter) && kotlin.jvm.internal.s.e(this.result, success.result);
            }

            public int hashCode() {
                return (this.painter.hashCode() * 31) + this.result.hashCode();
            }

            public String toString() {
                return "Success(painter=" + this.painter + ", result=" + this.result + ")";
            }
        }

        /* JADX INFO: renamed from: c */
        z4.c getPainter();
    }

    /* JADX INFO: compiled from: AsyncImagePainter.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.compose.AsyncImagePainter$launchJob$1", f = "AsyncImagePainter.kt", l = {234, 238}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f86535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f86536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f86537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f86538d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Input f86540f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Input input, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f86540f = input;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return e.this.new d(this.f86540f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
        
            if (r6 == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r5.f86538d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L33
                if (r1 == r3) goto L27
                if (r1 != r2) goto L1f
                java.lang.Object r0 = r5.f86537c
                xb.e r0 = (xb.e) r0
                java.lang.Object r1 = r5.f86536b
                lc.f r1 = (lc.ImageRequest) r1
                java.lang.Object r1 = r5.f86535a
                xb.h r1 = (xb.h) r1
                l30.v.b(r6)
                goto L95
            L1f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L27:
                java.lang.Object r0 = r5.f86536b
                lc.f r0 = (lc.ImageRequest) r0
                java.lang.Object r0 = r5.f86535a
                xb.h r0 = (xb.h) r0
                l30.v.b(r6)
                goto L65
            L33:
                l30.v.b(r6)
                xb.e r6 = xb.e.this
                xb.h r6 = r6.getPreviewHandler()
                if (r6 == 0) goto L68
                xb.e r1 = xb.e.this
                xb.e$b r2 = r5.f86540f
                lc.f r2 = r2.getRequest()
                lc.f r1 = xb.e.r(r1, r2, r3)
                xb.e$b r2 = r5.f86540f
                wb.s r2 = r2.getImageLoader()
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.l.a(r6)
                r5.f86535a = r4
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.l.a(r1)
                r5.f86536b = r4
                r5.f86538d = r3
                java.lang.Object r6 = r6.a(r2, r1, r5)
                if (r6 != r0) goto L65
                goto L93
            L65:
                xb.e$c r6 = (xb.e.c) r6
                goto L9b
            L68:
                xb.e r1 = xb.e.this
                xb.e$b r3 = r5.f86540f
                lc.f r3 = r3.getRequest()
                r4 = 0
                lc.f r1 = xb.e.r(r1, r3, r4)
                xb.e r3 = xb.e.this
                xb.e$b r4 = r5.f86540f
                wb.s r4 = r4.getImageLoader()
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r6)
                r5.f86535a = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r1)
                r5.f86536b = r6
                r5.f86537c = r3
                r5.f86538d = r2
                java.lang.Object r6 = r4.c(r1, r5)
                if (r6 != r0) goto L94
            L93:
                return r0
            L94:
                r0 = r3
            L95:
                lc.i r6 = (lc.i) r6
                xb.e$c r6 = xb.e.q(r0, r6)
            L9b:
                xb.e r0 = xb.e.this
                xb.e.s(r0, r6)
                l30.j0 r6 = l30.j0.f45804a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: xb.e.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public e(Input input) {
        this._input = input;
        b0<Input> b0VarA = r0.a(input);
        this.inputFlow = b0VarA;
        this.input = i70.i.b(b0VarA);
        b0<c> b0VarA2 = r0.a(c.a.f86529a);
        this.stateFlow = b0VarA2;
        this.state = i70.i.b(b0VarA2);
    }

    private final void C(long j11) {
        if (u4.k.f(this.drawSize, j11)) {
            return;
        }
        this.drawSize = j11;
        a0<u4.k> a0Var = this.drawSizeFlow;
        if (a0Var != null) {
            a0Var.a(u4.k.c(j11));
        }
    }

    private final void F(z4.c cVar) {
        this.painter.setValue(cVar);
    }

    private final void H(b2 b2Var) {
        b2 b2Var2 = this.rememberJob;
        if (b2Var2 != null) {
            b2.a.a(b2Var2, null, 1, null);
        }
        this.rememberJob = b2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c L(lc.i iVar) {
        if (iVar instanceof SuccessResult) {
            SuccessResult successResult = (SuccessResult) iVar;
            return new c.Success(n.a(successResult.getImage(), successResult.getRequest().getContext(), this.filterQuality), successResult);
        }
        if (!(iVar instanceof ErrorResult)) {
            throw new NoWhenBranchMatchedException();
        }
        ErrorResult errorResult = (ErrorResult) iVar;
        wb.n image = errorResult.getImage();
        return new c.Error(image != null ? n.a(image, errorResult.getRequest().getContext(), this.filterQuality) : null, errorResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageRequest M(ImageRequest request, boolean isPreview) {
        mc.i sizeResolver = request.getSizeResolver();
        if (sizeResolver instanceof l) {
            ((l) sizeResolver).z(z());
        }
        ImageRequest.a aVarH = ImageRequest.A(request, null, 1, null).h(new C1279e(request, this));
        if (request.getDefined().getSizeResolver() == null) {
            aVarH.g(mc.i.f49707b);
        }
        if (request.getDefined().getScale() == null) {
            aVarH.f(yb.o.p(this.contentScale));
        }
        if (request.getDefined().getPrecision() == null) {
            aVarH.e(mc.c.INEXACT);
        }
        if (isPreview) {
            aVarH.b(p30.i.f60821a);
        }
        return aVarH.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(c state) {
        c value = this.stateFlow.getValue();
        c cVarInvoke = this.transform.invoke(state);
        this.stateFlow.setValue(cVarInvoke);
        z4.c cVarA = g.a(value, cVarInvoke, this.contentScale);
        if (cVarA == null) {
            cVarA = cVarInvoke.getPainter();
        }
        F(cVarA);
        if (value.getPainter() != cVarInvoke.getPainter()) {
            Object painter = value.getPainter();
            InterfaceC3836g4 interfaceC3836g4 = painter instanceof InterfaceC3836g4 ? (InterfaceC3836g4) painter : null;
            if (interfaceC3836g4 != null) {
                interfaceC3836g4.h();
            }
            Object painter2 = cVarInvoke.getPainter();
            InterfaceC3836g4 interfaceC3836g42 = painter2 instanceof InterfaceC3836g4 ? (InterfaceC3836g4) painter2 : null;
            if (interfaceC3836g42 != null) {
                interfaceC3836g42.c();
            }
        }
        z30.l<? super c, j0> lVar = this.onState;
        if (lVar != null) {
            lVar.invoke(cVarInvoke);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final z4.c u() {
        return (z4.c) this.painter.getValue();
    }

    private final void y() {
        Input input = this._input;
        if (input == null) {
            return;
        }
        H(yb.h.a(w(), new d(input, null)));
    }

    private final i70.g<u4.k> z() {
        a0<u4.k> a0VarB = this.drawSizeFlow;
        if (a0VarB == null) {
            a0VarB = h0.b(1, 0, h70.a.DROP_OLDEST, 2, null);
            long j11 = this.drawSize;
            if (j11 != 9205357640488583168L) {
                a0VarB.a(u4.k.c(j11));
            }
            this.drawSizeFlow = a0VarB;
        }
        return a0VarB;
    }

    public final void A() {
        if (this._input == null) {
            H(null);
        } else if (this.isRemembered) {
            y();
        }
    }

    public final void B(InterfaceC2414l interfaceC2414l) {
        this.contentScale = interfaceC2414l;
    }

    public final void D(int i11) {
        this.filterQuality = i11;
    }

    public final void E(z30.l<? super c, j0> lVar) {
        this.onState = lVar;
    }

    public final void G(h hVar) {
        this.previewHandler = hVar;
    }

    public final void I(o0 o0Var) {
        this.scope = o0Var;
    }

    public final void J(z30.l<? super c, ? extends c> lVar) {
        this.transform = lVar;
    }

    public final void K(Input input) {
        if (kotlin.jvm.internal.s.e(this._input, input)) {
            return;
        }
        this._input = input;
        A();
        if (input != null) {
            this.inputFlow.setValue(input);
        }
    }

    @Override // z4.c
    protected boolean a(float alpha) {
        this.alpha = alpha;
        return true;
    }

    @Override // z4.c
    protected boolean b(s1 colorFilter) {
        this.colorFilter = colorFilter;
        return true;
    }

    @Override // kotlin.InterfaceC3836g4
    public void c() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            Object objU = u();
            InterfaceC3836g4 interfaceC3836g4 = objU instanceof InterfaceC3836g4 ? (InterfaceC3836g4) objU : null;
            if (interfaceC3836g4 != null) {
                interfaceC3836g4.c();
            }
            y();
            this.isRemembered = true;
            j0 j0Var = j0.f45804a;
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // kotlin.InterfaceC3836g4
    public void d() {
        H(null);
        Object objU = u();
        InterfaceC3836g4 interfaceC3836g4 = objU instanceof InterfaceC3836g4 ? (InterfaceC3836g4) objU : null;
        if (interfaceC3836g4 != null) {
            interfaceC3836g4.d();
        }
        this.isRemembered = false;
    }

    @Override // kotlin.InterfaceC3836g4
    public void h() {
        H(null);
        Object objU = u();
        InterfaceC3836g4 interfaceC3836g4 = objU instanceof InterfaceC3836g4 ? (InterfaceC3836g4) objU : null;
        if (interfaceC3836g4 != null) {
            interfaceC3836g4.h();
        }
        this.isRemembered = false;
    }

    @Override // z4.c
    /* JADX INFO: renamed from: k */
    public long getIntrinsicSize() {
        z4.c cVarU = u();
        return cVarU != null ? cVarU.getIntrinsicSize() : u4.k.INSTANCE.a();
    }

    @Override // z4.c
    protected void m(x4.f fVar) {
        C(fVar.a());
        z4.c cVarU = u();
        if (cVarU != null) {
            cVarU.j(fVar, fVar.a(), this.alpha, this.colorFilter);
        }
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final int getFilterQuality() {
        return this.filterQuality;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final h getPreviewHandler() {
        return this.previewHandler;
    }

    public final o0 w() {
        o0 o0Var = this.scope;
        if (o0Var != null) {
            return o0Var;
        }
        kotlin.jvm.internal.s.y("scope");
        return null;
    }

    public final p0<c> x() {
        return this.state;
    }

    /* JADX INFO: renamed from: xb.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"xb/e$e", "Lpc/a;", "Lwb/n;", "placeholder", "Ll30/j0;", "b", "(Lwb/n;)V", "error", "a", "result", "c", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C1279e implements pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImageRequest f86541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f86542b;

        public C1279e(ImageRequest imageRequest, e eVar) {
            this.f86541a = imageRequest;
            this.f86542b = eVar;
        }

        @Override // pc.a
        public void b(wb.n placeholder) {
            this.f86542b.N(new c.Loading(placeholder != null ? n.a(placeholder, this.f86541a.getContext(), this.f86542b.getFilterQuality()) : null));
        }

        @Override // pc.a
        public void a(wb.n error) {
        }

        @Override // pc.a
        public void c(wb.n result) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c o(c cVar) {
        return cVar;
    }
}
