package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import kotlin.AbstractC3870l3;
import kotlin.C3804c0;
import kotlin.C3881n0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import l6.i;
import v4.r1;
import v4.t1;
import y3.j;
import y3.k;

/* JADX INFO: renamed from: v3.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ColorScheme.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u001aí\u0003\u00102\u001a\u0002012\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u00002\b\b\u0002\u0010%\u001a\u00020\u00002\b\b\u0002\u0010&\u001a\u00020\u00002\b\b\u0002\u0010'\u001a\u00020\u00002\b\b\u0002\u0010(\u001a\u00020\u00002\b\b\u0002\u0010)\u001a\u00020\u00002\b\b\u0002\u0010*\u001a\u00020\u00002\b\b\u0002\u0010+\u001a\u00020\u00002\b\b\u0002\u0010,\u001a\u00020\u00002\b\b\u0002\u0010-\u001a\u00020\u00002\b\b\u0002\u0010.\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\u00002\b\b\u0002\u00100\u001a\u00020\u0000¢\u0006\u0004\b2\u00103\u001a\u001b\u00105\u001a\u00020\u0000*\u0002012\u0006\u00104\u001a\u00020\u0000H\u0007¢\u0006\u0004\b5\u00106\u001a\u0017\u00107\u001a\u00020\u00002\u0006\u00104\u001a\u00020\u0000H\u0007¢\u0006\u0004\b7\u00108\u001a\u001b\u0010;\u001a\u00020\u0000*\u0002012\u0006\u0010:\u001a\u000209H\u0007¢\u0006\u0004\b;\u0010<\u001a\u001b\u0010?\u001a\u00020\u0000*\u0002012\u0006\u0010>\u001a\u00020=H\u0001¢\u0006\u0004\b?\u0010@\u001a#\u0010A\u001a\u00020\u0000*\u0002012\u0006\u00104\u001a\u00020\u00002\u0006\u0010:\u001a\u000209H\u0001¢\u0006\u0004\bA\u0010B\" \u0010H\u001a\b\u0012\u0004\u0012\u0002010C8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020I0C8\u0006¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010G\"\u0018\u0010>\u001a\u00020\u0000*\u00020=8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bM\u0010N¨\u0006O"}, d2 = {"Lv4/r1;", "primary", "onPrimary", "primaryContainer", "onPrimaryContainer", "inversePrimary", "secondary", "onSecondary", "secondaryContainer", "onSecondaryContainer", "tertiary", "onTertiary", "tertiaryContainer", "onTertiaryContainer", "background", "onBackground", "surface", "onSurface", "surfaceVariant", "onSurfaceVariant", "surfaceTint", "inverseSurface", "inverseOnSurface", "error", "onError", "errorContainer", "onErrorContainer", "outline", "outlineVariant", "scrim", "surfaceBright", "surfaceContainer", "surfaceContainerHigh", "surfaceContainerHighest", "surfaceContainerLow", "surfaceContainerLowest", "surfaceDim", "primaryFixed", "primaryFixedDim", "onPrimaryFixed", "onPrimaryFixedVariant", "secondaryFixed", "secondaryFixedDim", "onSecondaryFixed", "onSecondaryFixedVariant", "tertiaryFixed", "tertiaryFixedDim", "onTertiaryFixed", "onTertiaryFixedVariant", "Lv3/c1;", "k", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Lv3/c1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "f", "(Lv3/c1;J)J", "g", "(JLz3/q;I)J", "Ll6/i;", "elevation", "m", "(Lv3/c1;F)J", "Ly3/k;", "value", "h", "(Lv3/c1;Ly3/k;)J", "e", "(Lv3/c1;JFLz3/q;I)J", "Lz3/l3;", "a", "Lz3/l3;", "i", "()Lz3/l3;", "LocalColorScheme", "", "b", "getLocalTonalElevationEnabled", "LocalTonalElevationEnabled", "j", "(Ly3/k;Lz3/q;I)J", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3292f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<ColorScheme> f77846a = C3881n0.j(new z30.a() { // from class: v3.d1
        @Override // z30.a
        public final Object invoke() {
            return C3292f1.c();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC3870l3<Boolean> f77847b = C3881n0.j(new z30.a() { // from class: v3.e1
        @Override // z30.a
        public final Object invoke() {
            return Boolean.valueOf(C3292f1.d());
        }
    });

    /* JADX INFO: renamed from: v3.f1$a */
    /* JADX INFO: compiled from: ColorScheme.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77848a;

        static {
            int[] iArr = new int[k.values().length];
            try {
                iArr[k.Background.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[k.Error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[k.ErrorContainer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[k.InverseOnSurface.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[k.InversePrimary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[k.InverseSurface.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[k.OnBackground.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[k.OnError.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[k.OnErrorContainer.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[k.OnPrimary.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[k.OnPrimaryContainer.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[k.OnSecondary.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[k.OnSecondaryContainer.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[k.OnSurface.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[k.OnSurfaceVariant.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[k.SurfaceTint.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[k.OnTertiary.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[k.OnTertiaryContainer.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[k.Outline.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[k.OutlineVariant.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[k.Primary.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[k.PrimaryContainer.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[k.Scrim.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[k.Secondary.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[k.SecondaryContainer.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[k.Surface.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[k.SurfaceVariant.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[k.SurfaceBright.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[k.SurfaceContainer.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[k.SurfaceContainerHigh.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[k.SurfaceContainerHighest.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[k.SurfaceContainerLow.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[k.SurfaceContainerLowest.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[k.SurfaceDim.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[k.Tertiary.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[k.TertiaryContainer.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[k.PrimaryFixed.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[k.PrimaryFixedDim.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[k.OnPrimaryFixed.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[k.OnPrimaryFixedVariant.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[k.SecondaryFixed.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[k.SecondaryFixedDim.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[k.OnSecondaryFixed.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[k.OnSecondaryFixedVariant.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[k.TertiaryFixed.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[k.TertiaryFixedDim.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[k.OnTertiaryFixed.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[k.OnTertiaryFixedVariant.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            f77848a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ColorScheme c() {
        return l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d() {
        return true;
    }

    public static final long e(ColorScheme colorScheme, long j11, float f11, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1610977682, i11, -1, "androidx.compose.material3.applyTonalElevation (ColorScheme.kt:1539)");
        }
        boolean zBooleanValue = ((Boolean) interfaceC3901q.Q(f77847b)).booleanValue();
        if (r1.p(j11, colorScheme.getSurface()) && zBooleanValue) {
            j11 = m(colorScheme, f11);
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j11;
    }

    public static final long f(ColorScheme colorScheme, long j11) {
        return r1.p(j11, colorScheme.getPrimary()) ? colorScheme.getOnPrimary() : r1.p(j11, colorScheme.getSecondary()) ? colorScheme.getOnSecondary() : r1.p(j11, colorScheme.getTertiary()) ? colorScheme.getOnTertiary() : r1.p(j11, colorScheme.getBackground()) ? colorScheme.getOnBackground() : r1.p(j11, colorScheme.getError()) ? colorScheme.getOnError() : r1.p(j11, colorScheme.getPrimaryContainer()) ? colorScheme.getOnPrimaryFixed() : r1.p(j11, colorScheme.getSecondaryContainer()) ? colorScheme.getOnSecondaryContainer() : r1.p(j11, colorScheme.getTertiaryContainer()) ? colorScheme.getOnTertiaryContainer() : r1.p(j11, colorScheme.getErrorContainer()) ? colorScheme.getOnErrorContainer() : r1.p(j11, colorScheme.getInverseSurface()) ? colorScheme.getInverseOnSurface() : r1.p(j11, colorScheme.getSurface()) ? colorScheme.getOnSurface() : r1.p(j11, colorScheme.getSurfaceVariant()) ? colorScheme.getOnSurfaceVariant() : r1.p(j11, colorScheme.getSurfaceBright()) ? colorScheme.getOnSurface() : r1.p(j11, colorScheme.getSurfaceContainer()) ? colorScheme.getOnSurface() : r1.p(j11, colorScheme.getSurfaceContainerHigh()) ? colorScheme.getOnSurface() : r1.p(j11, colorScheme.getSurfaceContainerHighest()) ? colorScheme.getOnSurface() : r1.p(j11, colorScheme.getSurfaceContainerLow()) ? colorScheme.getOnSurface() : r1.p(j11, colorScheme.getSurfaceContainerLowest()) ? colorScheme.getOnSurface() : r1.p(j11, colorScheme.getSurfaceDim()) ? colorScheme.getOnSurface() : r1.p(j11, colorScheme.getPrimaryFixed()) ? colorScheme.getOnPrimaryFixed() : r1.p(j11, colorScheme.getPrimaryFixedDim()) ? colorScheme.getOnPrimaryFixed() : r1.p(j11, colorScheme.getSecondaryFixed()) ? colorScheme.getOnSecondaryFixed() : r1.p(j11, colorScheme.getSecondaryFixedDim()) ? colorScheme.getOnSecondaryFixed() : r1.p(j11, colorScheme.getTertiaryFixed()) ? colorScheme.getOnTertiaryFixed() : r1.p(j11, colorScheme.getTertiaryFixedDim()) ? colorScheme.getOnTertiaryFixed() : r1.INSTANCE.h();
    }

    public static final long g(long j11, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(509589638, i11, -1, "androidx.compose.material3.contentColorFor (ColorScheme.kt:1112)");
        }
        interfaceC3901q.Y(89374938);
        long jF = f(C3294f3.f77854a.a(interfaceC3901q, 6), j11);
        if (jF == 16) {
            jF = ((r1) interfaceC3901q.Q(C3412n1.a())).getValue();
        }
        interfaceC3901q.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return jF;
    }

    public static final long h(ColorScheme colorScheme, k kVar) {
        switch (a.f77848a[kVar.ordinal()]) {
            case 1:
                return colorScheme.getBackground();
            case 2:
                return colorScheme.getError();
            case 3:
                return colorScheme.getErrorContainer();
            case 4:
                return colorScheme.getInverseOnSurface();
            case 5:
                return colorScheme.getInversePrimary();
            case 6:
                return colorScheme.getInverseSurface();
            case 7:
                return colorScheme.getOnBackground();
            case 8:
                return colorScheme.getOnError();
            case 9:
                return colorScheme.getOnErrorContainer();
            case 10:
                return colorScheme.getOnPrimary();
            case 11:
                return colorScheme.getOnPrimaryFixed();
            case 12:
                return colorScheme.getOnSecondary();
            case 13:
                return colorScheme.getOnSecondaryContainer();
            case 14:
                return colorScheme.getOnSurface();
            case 15:
                return colorScheme.getOnSurfaceVariant();
            case 16:
                return colorScheme.getSurfaceTint();
            case 17:
                return colorScheme.getOnTertiary();
            case 18:
                return colorScheme.getOnTertiaryContainer();
            case 19:
                return colorScheme.getOutline();
            case 20:
                return colorScheme.getOutlineVariant();
            case 21:
                return colorScheme.getPrimary();
            case 22:
                return colorScheme.getPrimaryContainer();
            case 23:
                return colorScheme.getScrim();
            case 24:
                return colorScheme.getSecondary();
            case 25:
                return colorScheme.getSecondaryContainer();
            case 26:
                return colorScheme.getSurface();
            case 27:
                return colorScheme.getSurfaceVariant();
            case 28:
                return colorScheme.getSurfaceBright();
            case 29:
                return colorScheme.getSurfaceContainer();
            case 30:
                return colorScheme.getSurfaceContainerHigh();
            case 31:
                return colorScheme.getSurfaceContainerHighest();
            case 32:
                return colorScheme.getSurfaceContainerLow();
            case 33:
                return colorScheme.getSurfaceContainerLowest();
            case 34:
                return colorScheme.getSurfaceDim();
            case 35:
                return colorScheme.getTertiary();
            case 36:
                return colorScheme.getTertiaryContainer();
            case 37:
                return colorScheme.getPrimaryFixed();
            case 38:
                return colorScheme.getPrimaryFixedDim();
            case 39:
                return colorScheme.getOnPrimaryFixed();
            case 40:
                return colorScheme.getOnPrimaryFixedVariant();
            case 41:
                return colorScheme.getSecondaryFixed();
            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                return colorScheme.getSecondaryFixedDim();
            case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
                return colorScheme.getOnSecondaryFixed();
            case 44:
                return colorScheme.getOnSecondaryFixedVariant();
            case 45:
                return colorScheme.getTertiaryFixed();
            case 46:
                return colorScheme.getTertiaryFixedDim();
            case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                return colorScheme.getOnTertiaryFixed();
            case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                return colorScheme.getOnTertiaryFixedVariant();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final AbstractC3870l3<ColorScheme> i() {
        return f77846a;
    }

    public static final long j(k kVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-810780884, i11, -1, "androidx.compose.material3.<get-value> (ColorScheme.kt:1524)");
        }
        long jH = h(C3294f3.f77854a.a(interfaceC3901q, 6), kVar);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return jH;
    }

    public static final ColorScheme k(long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j51, long j52, long j53, long j54, long j55, long j56, long j57, long j58, long j59, long j61, long j62, long j63) {
        return new ColorScheme(j11, j12, j13, j14, j15, j16, j17, j18, j19, j21, j22, j23, j24, j25, j26, j27, j28, j29, j31, j32, j33, j34, j35, j36, j37, j38, j39, j41, j42, j43, j49, j44, j45, j46, j47, j48, j51, j52, j53, j54, j55, j56, j57, j58, j59, j61, j62, j63, null);
    }

    public static /* synthetic */ ColorScheme l(long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j51, long j52, long j53, long j54, long j55, long j56, long j57, long j58, long j59, long j61, long j62, long j63, int i11, int i12, Object obj) {
        long jZ = (i11 & 1) != 0 ? j.f89077a.z() : j11;
        long j64 = (i11 & 2) != 0 ? j.f89077a.j() : j12;
        long jA = (i11 & 4) != 0 ? j.f89077a.A() : j13;
        long jK = (i11 & 8) != 0 ? j.f89077a.k() : j14;
        long jE = (i11 & 16) != 0 ? j.f89077a.e() : j15;
        long jE2 = (i11 & 32) != 0 ? j.f89077a.E() : j16;
        long jN = (i11 & 64) != 0 ? j.f89077a.n() : j17;
        long j65 = jZ;
        long jF = (i11 & 128) != 0 ? j.f89077a.F() : j18;
        long jO = (i11 & 256) != 0 ? j.f89077a.o() : j19;
        long jR = (i11 & 512) != 0 ? j.f89077a.R() : j21;
        long jT = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? j.f89077a.t() : j22;
        long jS = (i11 & 2048) != 0 ? j.f89077a.S() : j23;
        long jU = (i11 & 4096) != 0 ? j.f89077a.u() : j24;
        long jA2 = (i11 & 8192) != 0 ? j.f89077a.a() : j25;
        long jG = (i11 & 16384) != 0 ? j.f89077a.g() : j26;
        long jI = (i11 & 32768) != 0 ? j.f89077a.I() : j27;
        long jR2 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? j.f89077a.r() : j28;
        long jQ = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? j.f89077a.Q() : j29;
        long jS2 = (i11 & 262144) != 0 ? j.f89077a.s() : j31;
        long j66 = (i11 & 524288) != 0 ? j65 : j32;
        long jF2 = (i11 & 1048576) != 0 ? j.f89077a.f() : j33;
        long jD = (i11 & 2097152) != 0 ? j.f89077a.d() : j34;
        long jB = (i11 & 4194304) != 0 ? j.f89077a.b() : j35;
        long jH = (i11 & 8388608) != 0 ? j.f89077a.h() : j36;
        long jC = (i11 & 16777216) != 0 ? j.f89077a.c() : j37;
        long jI2 = (i11 & 33554432) != 0 ? j.f89077a.i() : j38;
        long jX = (i11 & 67108864) != 0 ? j.f89077a.x() : j39;
        long jY = (i11 & 134217728) != 0 ? j.f89077a.y() : j41;
        long jD2 = (i11 & 268435456) != 0 ? j.f89077a.D() : j42;
        long J = (i11 & 536870912) != 0 ? j.f89077a.J() : j43;
        long jK2 = (i11 & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? j.f89077a.K() : j44;
        long jL = (i11 & Integer.MIN_VALUE) != 0 ? j.f89077a.L() : j45;
        long jM = (i12 & 1) != 0 ? j.f89077a.M() : j46;
        long jN2 = (i12 & 2) != 0 ? j.f89077a.N() : j47;
        long jO2 = (i12 & 4) != 0 ? j.f89077a.O() : j48;
        long jP = (i12 & 8) != 0 ? j.f89077a.P() : j49;
        long jB2 = (i12 & 16) != 0 ? j.f89077a.B() : j51;
        long jC2 = (i12 & 32) != 0 ? j.f89077a.C() : j52;
        long jL2 = (i12 & 64) != 0 ? j.f89077a.l() : j53;
        long jM2 = (i12 & 128) != 0 ? j.f89077a.m() : j54;
        long jG2 = (i12 & 256) != 0 ? j.f89077a.G() : j55;
        long jH2 = (i12 & 512) != 0 ? j.f89077a.H() : j56;
        long jP2 = (i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? j.f89077a.p() : j57;
        long jQ2 = (i12 & 2048) != 0 ? j.f89077a.q() : j58;
        long jT2 = (i12 & 4096) != 0 ? j.f89077a.T() : j59;
        long jU2 = (i12 & 8192) != 0 ? j.f89077a.U() : j61;
        long jV = (i12 & 16384) != 0 ? j.f89077a.v() : j62;
        if ((i12 & 32768) != 0) {
            j63 = j.f89077a.w();
        }
        return k(j65, j64, jA, jK, jE, jE2, jN, jF, jO, jR, jT, jS, jU, jA2, jG, jI, jR2, jQ, jS2, j66, jF2, jD, jB, jH, jC, jI2, jX, jY, jD2, J, jK2, jL, jM, jN2, jO2, jP, jB2, jC2, jL2, jM2, jG2, jH2, jP2, jQ2, jT2, jU2, jV, j63);
    }

    public static final long m(ColorScheme colorScheme, float f11) {
        if (i.l(f11, i.j(0))) {
            return colorScheme.getSurface();
        }
        return t1.g(r1.n(colorScheme.getSurfaceTint(), ((((float) Math.log(f11 + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface());
    }
}
