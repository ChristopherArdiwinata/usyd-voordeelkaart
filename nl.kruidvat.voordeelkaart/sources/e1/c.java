package e1;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.view.SurfaceHolder;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.o;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import b1.a2;
import b1.g1;
import b1.p0;
import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import v1.g;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: UseCaseType.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u001f\b\u0002\u0012\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Le1/c;", "", "Ljava/lang/Class;", "surfaceClass", "", "defaultImageFormat", "<init>", "(Ljava/lang/String;ILjava/lang/Class;I)V", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Class;", "b", "()Ljava/lang/Class;", "I", "getDefaultImageFormat", "()I", "Companion", "a", "PREVIEW", "IMAGE_CAPTURE", "VIDEO_CAPTURE", "STREAM_SHARING", "UNDEFINED", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int defaultImageFormat;
    private final Class<?> surfaceClass;
    public static final c PREVIEW = new c("PREVIEW", 0, SurfaceHolder.class, 34);
    public static final c IMAGE_CAPTURE = new c("IMAGE_CAPTURE", 1, null, 256);
    public static final c VIDEO_CAPTURE = new c("VIDEO_CAPTURE", 2, MediaCodec.class, 34);
    public static final c STREAM_SHARING = new c("STREAM_SHARING", 3, SurfaceTexture.class, 34);
    public static final c UNDEFINED = new c("UNDEFINED", 4, null, 34);

    /* JADX INFO: renamed from: e1.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UseCaseType.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u0007*\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0013\u0010\r\u001a\u00020\u0007*\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\u0007*\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f*\u0006\u0012\u0002\b\u00030\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0004*\u00020\u0005H\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Le1/c$a;", "", "<init>", "()V", "Lf1/b;", "Lb1/a2;", "useCase", "", "d", "(Lf1/b;Lb1/a2;)Z", "e", "(Lb1/a2;)Z", "f", "h", "g", "Le1/c;", "c", "(Lb1/a2;)Le1/c;", "Landroidx/camera/core/impl/d0;", "b", "(Landroidx/camera/core/impl/d0;)Le1/c;", "a", "(Lb1/a2;)Lf1/b;", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: e1.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UseCaseType.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public /* synthetic */ class C0352a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f24630a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final /* synthetic */ int[] f24631b;

            static {
                int[] iArr = new int[e0.b.values().length];
                try {
                    iArr[e0.b.IMAGE_CAPTURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[e0.b.PREVIEW.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[e0.b.VIDEO_CAPTURE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[e0.b.STREAM_SHARING.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f24630a = iArr;
                int[] iArr2 = new int[f1.b.values().length];
                try {
                    iArr2[f1.b.DYNAMIC_RANGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[f1.b.FPS_RANGE.ordinal()] = 2;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[f1.b.VIDEO_STABILIZATION.ordinal()] = 3;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[f1.b.IMAGE_FORMAT.ordinal()] = 4;
                } catch (NoSuchFieldError unused8) {
                }
                f24631b = iArr2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean d(f1.b bVar, a2 a2Var) {
            int i11 = C0352a.f24631b[bVar.ordinal()];
            if (i11 == 1) {
                return e(a2Var);
            }
            if (i11 == 2) {
                return f(a2Var);
            }
            if (i11 == 3) {
                return h(a2Var);
            }
            if (i11 == 4) {
                return g(a2Var);
            }
            throw new NoWhenBranchMatchedException();
        }

        private final boolean e(a2 a2Var) {
            return a2Var.e().P();
        }

        private final boolean f(a2 a2Var) {
            return a2Var.e().e0();
        }

        private final boolean g(a2 a2Var) {
            return a2Var.e().b(o.U);
        }

        private final boolean h(a2 a2Var) {
            return a2Var.e().b(d0.H) || a2Var.e().b(d0.I);
        }

        public final f1.b a(a2 a2Var) {
            f1.b next;
            s.i(a2Var, "<this>");
            Iterator<f1.b> it = f1.b.b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (c.INSTANCE.d(next, a2Var)) {
                    break;
                }
            }
            return next;
        }

        public final c b(d0<?> d0Var) {
            s.i(d0Var, "<this>");
            int i11 = C0352a.f24630a[d0Var.W().ordinal()];
            return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? c.UNDEFINED : c.STREAM_SHARING : c.VIDEO_CAPTURE : c.PREVIEW : c.IMAGE_CAPTURE;
        }

        public final c c(a2 a2Var) {
            s.i(a2Var, "<this>");
            return a2Var instanceof g1 ? c.PREVIEW : a2Var instanceof p0 ? c.IMAGE_CAPTURE : CameraUseCaseAdapter.d0(a2Var) ? c.VIDEO_CAPTURE : a2Var instanceof g ? c.STREAM_SHARING : c.UNDEFINED;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: UseCaseType.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24632a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.PREVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.IMAGE_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.VIDEO_CAPTURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.STREAM_SHARING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.UNDEFINED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f24632a = iArr;
        }
    }

    static {
        c[] cVarArrA = a();
        $VALUES = cVarArrA;
        $ENTRIES = r30.b.a(cVarArrA);
        INSTANCE = new Companion(null);
    }

    private c(String str, int i11, Class cls, int i12) {
        this.surfaceClass = cls;
        this.defaultImageFormat = i12;
    }

    private static final /* synthetic */ c[] a() {
        return new c[]{PREVIEW, IMAGE_CAPTURE, VIDEO_CAPTURE, STREAM_SHARING, UNDEFINED};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    public final Class<?> b() {
        return this.surfaceClass;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i11 = b.f24632a[ordinal()];
        if (i11 == 1) {
            return "Preview";
        }
        if (i11 == 2) {
            return "ImageCapture";
        }
        if (i11 == 3) {
            return "VideoCapture";
        }
        if (i11 == 4) {
            return "StreamSharing";
        }
        if (i11 == 5) {
            return "Undefined";
        }
        throw new NoWhenBranchMatchedException();
    }
}
