package i1;

import android.util.Size;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: i1.m2, reason: from toString */
/* JADX INFO: compiled from: SurfaceConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0004\u001b'#\u001fB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u0019\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010*\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0018¨\u0006+"}, d2 = {"Li1/m2;", "", "Li1/m2$d;", "configType", "Li1/m2$b;", "configSize", "Li1/k2;", "streamUseCase", "<init>", "(Li1/m2$d;Li1/m2$b;Li1/k2;)V", "other", "", "j", "(Li1/m2;)Z", "Li1/n2;", "definition", "Landroid/util/Size;", "h", "(Li1/n2;)Landroid/util/Size;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", "a", "Li1/m2$d;", "getConfigType", "()Li1/m2$d;", "b", "Li1/m2$b;", "e", "()Li1/m2$b;", "c", "Li1/k2;", "i", "()Li1/k2;", "d", "I", "g", "imageFormat", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class SurfaceConfig {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k2 f35924f = k2.DEFAULT;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b[] f35925g = {b.S720P_16_9, b.S1080P_4_3, b.S1080P_16_9, b.S1440P_16_9, b.UHD, b.X_VGA};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<d, Integer> f35926h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Map<Integer, d> f35927i;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final d configType;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final b configSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final k2 streamUseCase;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int imageFormat;

    /* JADX INFO: renamed from: i1.m2$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SurfaceConfig.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 ¨\u0006\""}, d2 = {"Li1/m2$a;", "", "<init>", "()V", "Li1/m2$d;", "type", "Li1/m2$b;", "size", "Li1/k2;", "streamUseCase", "Li1/m2;", "b", "(Li1/m2$d;Li1/m2$b;Li1/k2;)Li1/m2;", "", "imageFormat", "d", "(I)Li1/m2$d;", "Landroid/util/Size;", "Li1/n2;", "surfaceSizeDefinition", "cameraMode", "Li1/m2$c;", "configSource", "f", "(ILandroid/util/Size;Li1/n2;ILi1/m2$c;Li1/k2;)Li1/m2;", "DEFAULT_STREAM_USE_CASE", "Li1/k2;", "", "FEATURE_COMBO_QUERY_SUPPORTED_SIZES", "[Li1/m2$b;", "", "IMAGE_FORMATS_BY_CONFIG_TYPE", "Ljava/util/Map;", "CONFIG_TYPES_BY_IMAGE_FORMAT", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ SurfaceConfig c(Companion companion, d dVar, b bVar, k2 k2Var, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                k2Var = SurfaceConfig.f35924f;
            }
            return companion.b(dVar, bVar, k2Var);
        }

        public static /* synthetic */ SurfaceConfig g(Companion companion, int i11, Size size, n2 n2Var, int i12, c cVar, k2 k2Var, int i13, Object obj) {
            if ((i13 & 8) != 0) {
                i12 = 0;
            }
            int i14 = i12;
            if ((i13 & 16) != 0) {
                cVar = c.CAPTURE_SESSION_TABLES;
            }
            c cVar2 = cVar;
            if ((i13 & 32) != 0) {
                k2Var = SurfaceConfig.f35924f;
            }
            return companion.f(i11, size, n2Var, i14, cVar2, k2Var);
        }

        public final SurfaceConfig a(d type, b size) {
            kotlin.jvm.internal.s.i(type, "type");
            kotlin.jvm.internal.s.i(size, "size");
            return c(this, type, size, null, 4, null);
        }

        public final SurfaceConfig b(d type, b size, k2 streamUseCase) {
            kotlin.jvm.internal.s.i(type, "type");
            kotlin.jvm.internal.s.i(size, "size");
            kotlin.jvm.internal.s.i(streamUseCase, "streamUseCase");
            return new SurfaceConfig(type, size, streamUseCase);
        }

        public final d d(int imageFormat) {
            d dVar = (d) SurfaceConfig.f35927i.get(Integer.valueOf(imageFormat));
            return dVar == null ? d.PRIV : dVar;
        }

        public final SurfaceConfig e(int i11, Size size, n2 surfaceSizeDefinition) {
            kotlin.jvm.internal.s.i(size, "size");
            kotlin.jvm.internal.s.i(surfaceSizeDefinition, "surfaceSizeDefinition");
            return g(this, i11, size, surfaceSizeDefinition, 0, null, null, 56, null);
        }

        public final SurfaceConfig f(int imageFormat, Size size, n2 surfaceSizeDefinition, int cameraMode, c configSource, k2 streamUseCase) {
            kotlin.jvm.internal.s.i(size, "size");
            kotlin.jvm.internal.s.i(surfaceSizeDefinition, "surfaceSizeDefinition");
            kotlin.jvm.internal.s.i(configSource, "configSource");
            kotlin.jvm.internal.s.i(streamUseCase, "streamUseCase");
            d dVarD = d(imageFormat);
            b bVar = b.NOT_SUPPORT;
            int iB = q1.c.b(size);
            if (cameraMode == 1) {
                if (iB <= q1.c.b(surfaceSizeDefinition.m(imageFormat))) {
                    bVar = b.S720P_16_9;
                } else if (iB <= q1.c.b(surfaceSizeDefinition.k(imageFormat))) {
                    bVar = b.S1440P_4_3;
                }
            } else if (configSource == c.FEATURE_COMBINATION_TABLE) {
                Size sizeG = surfaceSizeDefinition.g(imageFormat);
                b[] bVarArr = SurfaceConfig.f35925g;
                int length = bVarArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    }
                    b bVar2 = bVarArr[i11];
                    if (kotlin.jvm.internal.s.e(size, bVar2.getRelatedFixedSize())) {
                        bVar = bVar2;
                        break;
                    }
                    i11++;
                }
                if (bVar == b.NOT_SUPPORT && kotlin.jvm.internal.s.e(size, sizeG)) {
                    bVar = b.MAXIMUM;
                }
            } else if (iB <= q1.c.b(surfaceSizeDefinition.b())) {
                bVar = b.VGA;
            } else if (iB <= q1.c.b(surfaceSizeDefinition.i())) {
                bVar = b.PREVIEW;
            } else if (iB <= q1.c.b(surfaceSizeDefinition.j())) {
                bVar = b.RECORD;
            } else {
                Size sizeG2 = surfaceSizeDefinition.g(imageFormat);
                Size sizeO = surfaceSizeDefinition.o(imageFormat);
                if ((sizeG2 == null || iB <= q1.c.b(sizeG2)) && cameraMode != 2) {
                    bVar = b.MAXIMUM;
                } else if (sizeO != null && iB <= q1.c.b(sizeO)) {
                    bVar = b.ULTRA_MAXIMUM;
                }
            }
            return b(dVarD, bVar, streamUseCase);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: i1.m2$b */
    /* JADX INFO: compiled from: SurfaceConfig.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Li1/m2$b;", "", "", "id", "Landroid/util/Size;", "relatedFixedSize", "<init>", "(Ljava/lang/String;IILandroid/util/Size;)V", "I", "b", "()I", "Landroid/util/Size;", "c", "()Landroid/util/Size;", "VGA", "X_VGA", "S720P_16_9", "PREVIEW", "S1080P_4_3", "S1080P_16_9", "S1440P_4_3", "S1440P_16_9", "UHD", "RECORD", "MAXIMUM", "MAXIMUM_4_3", "MAXIMUM_16_9", "ULTRA_MAXIMUM", "NOT_SUPPORT", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b PREVIEW;
        public static final b RECORD;
        private final int id;
        private final Size relatedFixedSize;
        public static final b VGA = new b("VGA", 0, 0, new Size(640, 480));
        public static final b X_VGA = new b("X_VGA", 1, 1, new Size(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, 768));
        public static final b S720P_16_9 = new b("S720P_16_9", 2, 2, new Size(1280, 720));
        public static final b S1080P_4_3 = new b("S1080P_4_3", 4, 4, new Size(1440, 1080));
        public static final b S1080P_16_9 = new b("S1080P_16_9", 5, 5, new Size(1920, 1080));
        public static final b S1440P_4_3 = new b("S1440P_4_3", 6, 6, new Size(1920, 1440));
        public static final b S1440P_16_9 = new b("S1440P_16_9", 7, 7, new Size(2560, 1440));
        public static final b UHD = new b("UHD", 8, 8, new Size(3840, 2160));
        public static final b MAXIMUM = new b("MAXIMUM", 10, 10, null, 2, null);
        public static final b MAXIMUM_4_3 = new b("MAXIMUM_4_3", 11, 11, null, 2, null);
        public static final b MAXIMUM_16_9 = new b("MAXIMUM_16_9", 12, 12, null, 2, null);
        public static final b ULTRA_MAXIMUM = new b("ULTRA_MAXIMUM", 13, 13, null, 2, null);
        public static final b NOT_SUPPORT = new b("NOT_SUPPORT", 14, 14, null, 2, null);

        static {
            int i11 = 2;
            DefaultConstructorMarker defaultConstructorMarker = null;
            Size size = null;
            PREVIEW = new b("PREVIEW", 3, 3, size, i11, defaultConstructorMarker);
            RECORD = new b("RECORD", 9, 9, size, i11, defaultConstructorMarker);
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11, int i12, Size size) {
            this.id = i12;
            this.relatedFixedSize = size;
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{VGA, X_VGA, S720P_16_9, PREVIEW, S1080P_4_3, S1080P_16_9, S1440P_4_3, S1440P_16_9, UHD, RECORD, MAXIMUM, MAXIMUM_4_3, MAXIMUM_16_9, ULTRA_MAXIMUM, NOT_SUPPORT};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Size getRelatedFixedSize() {
            return this.relatedFixedSize;
        }

        /* synthetic */ b(String str, int i11, int i12, Size size, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i11, i12, (i13 & 2) != 0 ? null : size);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: i1.m2$c */
    /* JADX INFO: compiled from: SurfaceConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Li1/m2$c;", "", "<init>", "(Ljava/lang/String;I)V", "FEATURE_COMBINATION_TABLE", "CAPTURE_SESSION_TABLES", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c FEATURE_COMBINATION_TABLE = new c("FEATURE_COMBINATION_TABLE", 0);
        public static final c CAPTURE_SESSION_TABLES = new c("CAPTURE_SESSION_TABLES", 1);

        static {
            c[] cVarArrA = a();
            $VALUES = cVarArrA;
            $ENTRIES = r30.b.a(cVarArrA);
        }

        private c(String str, int i11) {
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{FEATURE_COMBINATION_TABLE, CAPTURE_SESSION_TABLES};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: i1.m2$d */
    /* JADX INFO: compiled from: SurfaceConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Li1/m2$d;", "", "<init>", "(Ljava/lang/String;I)V", "PRIV", "YUV", "JPEG", "JPEG_R", "RAW", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d PRIV = new d("PRIV", 0);
        public static final d YUV = new d("YUV", 1);
        public static final d JPEG = new d("JPEG", 2);
        public static final d JPEG_R = new d("JPEG_R", 3);
        public static final d RAW = new d("RAW", 4);

        static {
            d[] dVarArrA = a();
            $VALUES = dVarArrA;
            $ENTRIES = r30.b.a(dVarArrA);
        }

        private d(String str, int i11) {
        }

        private static final /* synthetic */ d[] a() {
            return new d[]{PRIV, YUV, JPEG, JPEG_R, RAW};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: i1.m2$e */
    /* JADX INFO: compiled from: SurfaceConfig.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35933a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.PREVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.RECORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.MAXIMUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.MAXIMUM_4_3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b.MAXIMUM_16_9.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[b.ULTRA_MAXIMUM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[b.NOT_SUPPORT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f35933a = iArr;
        }
    }

    static {
        Map<d, Integer> mapL = kotlin.collections.r0.l(l30.z.a(d.YUV, 35), l30.z.a(d.JPEG, 256), l30.z.a(d.JPEG_R, 4101), l30.z.a(d.RAW, 32), l30.z.a(d.PRIV, 34));
        f35926h = mapL;
        Set<Map.Entry<d, Integer>> setEntrySet = mapL.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(f40.k.f(kotlin.collections.r0.e(kotlin.collections.u.y(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (d) entry.getKey());
        }
        f35927i = linkedHashMap;
    }

    public SurfaceConfig(d configType, b configSize, k2 streamUseCase) {
        kotlin.jvm.internal.s.i(configType, "configType");
        kotlin.jvm.internal.s.i(configSize, "configSize");
        kotlin.jvm.internal.s.i(streamUseCase, "streamUseCase");
        this.configType = configType;
        this.configSize = configSize;
        this.streamUseCase = streamUseCase;
        Integer num = f35926h.get(configType);
        this.imageFormat = num != null ? num.intValue() : 0;
    }

    public static final SurfaceConfig c(d dVar, b bVar) {
        return INSTANCE.a(dVar, bVar);
    }

    public static final SurfaceConfig d(d dVar, b bVar, k2 k2Var) {
        return INSTANCE.b(dVar, bVar, k2Var);
    }

    public static final d f(int i11) {
        return INSTANCE.d(i11);
    }

    public static final SurfaceConfig k(int i11, Size size, n2 n2Var) {
        return INSTANCE.e(i11, size, n2Var);
    }

    public static final SurfaceConfig l(int i11, Size size, n2 n2Var, int i12, c cVar, k2 k2Var) {
        return INSTANCE.f(i11, size, n2Var, i12, cVar, k2Var);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final b getConfigSize() {
        return this.configSize;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurfaceConfig)) {
            return false;
        }
        SurfaceConfig surfaceConfig = (SurfaceConfig) other;
        return this.configType == surfaceConfig.configType && this.configSize == surfaceConfig.configSize && this.streamUseCase == surfaceConfig.streamUseCase;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getImageFormat() {
        return this.imageFormat;
    }

    public final Size h(n2 definition) {
        Size sizeI;
        kotlin.jvm.internal.s.i(definition, "definition");
        switch (e.f35933a[this.configSize.ordinal()]) {
            case 1:
                sizeI = definition.i();
                break;
            case 2:
                sizeI = definition.j();
                break;
            case 3:
                sizeI = definition.g(this.imageFormat);
                break;
            case 4:
                sizeI = definition.e(this.imageFormat);
                break;
            case 5:
                sizeI = definition.c(this.imageFormat);
                break;
            case 6:
                sizeI = definition.o(this.imageFormat);
                break;
            case 7:
                throw new IllegalStateException("Not supported config size");
            default:
                sizeI = this.configSize.getRelatedFixedSize();
                break;
        }
        kotlin.jvm.internal.s.f(sizeI);
        return sizeI;
    }

    public int hashCode() {
        return (((this.configType.hashCode() * 31) + this.configSize.hashCode()) * 31) + this.streamUseCase.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final k2 getStreamUseCase() {
        return this.streamUseCase;
    }

    public final boolean j(SurfaceConfig other) {
        k2 k2Var;
        kotlin.jvm.internal.s.i(other, "other");
        if (other.configSize.getId() > this.configSize.getId() || other.configType != this.configType) {
            return false;
        }
        k2 k2Var2 = this.streamUseCase;
        k2 k2Var3 = k2.DEFAULT;
        return k2Var2 == k2Var3 || (k2Var = other.streamUseCase) == k2Var3 || k2Var == k2Var2;
    }

    public String toString() {
        return "SurfaceConfig(configType=" + this.configType + ", configSize=" + this.configSize + ", streamUseCase=" + this.streamUseCase + ')';
    }
}
