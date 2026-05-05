package m3;

import android.graphics.PointF;
import androidx.compose.ui.platform.h3;
import com.adyen.threeds2.R;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import kotlin.n3;
import kotlin.y5;
import x5.TextLayoutResult;
import x5.a4;
import x5.l3;
import x5.p3;
import x5.z3;

/* JADX INFO: compiled from: HandwritingGesture.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\b\u001a\u0013\u0010\n\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0017\u001a\u00020\u0000*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001b\u001a\u00020\u0000*\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001b\u0010\u001e\u001a\u00020\u0000*\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a#\u0010#\u001a\u00020\u0005*\u00020\u00102\u0006\u0010 \u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001b\u0010&\u001a\u00020\u0006*\u00020%2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010'\u001a7\u0010+\u001a\u00020\u0000*\u0004\u0018\u00010(2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b+\u0010,\u001a/\u0010-\u001a\u00020\u0005*\u00020(2\u0006\u0010 \u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b-\u0010.\u001a9\u00101\u001a\u00020\u0000*\u0004\u0018\u00010%2\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b1\u00102\u001a%\u00104\u001a\u00020\u0005*\u00020(2\u0006\u00103\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b4\u00105\u001a#\u00109\u001a\u0002072\u0012\u00108\u001a\n\u0012\u0006\b\u0001\u0012\u00020706\"\u000207H\u0002¢\u0006\u0004\b9\u0010:\u001a\u001f\u0010=\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u0000H\u0002¢\u0006\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lx5/z3;", "", "text", "j", "(JLjava/lang/CharSequence;)J", "", "", "u", "(I)Z", "w", "x", "v", "Landroid/graphics/PointF;", "Lu4/e;", "z", "(Landroid/graphics/PointF;)J", "Lc3/n3;", "Lu4/g;", "rectInScreen", "Lx5/l3;", "granularity", "Lx5/p3;", "inclusionStrategy", "r", "(Lc3/n3;Lu4/g;ILx5/p3;)J", "startRectInScreen", "endRectInScreen", "s", "(Lc3/n3;Lu4/g;Lu4/g;ILx5/p3;)J", "offset", "y", "(Ljava/lang/CharSequence;I)J", "pointInScreen", "Landroidx/compose/ui/platform/h3;", "viewConfiguration", "n", "(Lc3/n3;JLandroidx/compose/ui/platform/h3;)I", "Lx5/s3;", "t", "(Lx5/s3;I)Z", "Lx5/p;", "Ll5/a0;", "layoutCoordinates", "q", "(Lx5/p;Lu4/g;Ll5/a0;ILx5/p3;)J", "o", "(Lx5/p;JLl5/a0;Landroidx/compose/ui/platform/h3;)I", "startPointInScreen", "endPointerInScreen", "p", "(Lx5/s3;JJLl5/a0;Landroidx/compose/ui/platform/h3;)J", "localPoint", "m", "(Lx5/p;JLandroidx/compose/ui/platform/h3;)I", "", "Lc6/j;", "editCommands", "k", "([Lc6/j;)Lc6/j;", "a", "b", "l", "(JJ)J", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a1 {

    /* JADX INFO: compiled from: HandwritingGesture.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"m3/a1$a", "Lc6/j;", "Lc6/n;", "buffer", "Ll30/j0;", "a", "(Lc6/n;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements c6.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c6.j[] f49013a;

        a(c6.j[] jVarArr) {
            this.f49013a = jVarArr;
        }

        @Override // c6.j
        public void a(c6.n buffer) {
            for (c6.j jVar : this.f49013a) {
                jVar.a(buffer);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(long j11, CharSequence charSequence) {
        int iN = z3.n(j11);
        int i11 = z3.i(j11);
        int iCodePointBefore = iN > 0 ? Character.codePointBefore(charSequence, iN) : 10;
        int iCodePointAt = i11 < charSequence.length() ? Character.codePointAt(charSequence, i11) : 10;
        if (x(iCodePointBefore) && (w(iCodePointAt) || v(iCodePointAt))) {
            do {
                iN -= Character.charCount(iCodePointBefore);
                if (iN == 0) {
                    break;
                }
                iCodePointBefore = Character.codePointBefore(charSequence, iN);
            } while (x(iCodePointBefore));
            return a4.b(iN, i11);
        }
        if (!x(iCodePointAt)) {
            return j11;
        }
        if (!w(iCodePointBefore) && !v(iCodePointBefore)) {
            return j11;
        }
        do {
            i11 += Character.charCount(iCodePointAt);
            if (i11 == charSequence.length()) {
                break;
            }
            iCodePointAt = Character.codePointAt(charSequence, i11);
        } while (x(iCodePointAt));
        return a4.b(iN, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c6.j k(c6.j... jVarArr) {
        return new a(jVarArr);
    }

    private static final long l(long j11, long j12) {
        return a4.b(Math.min(z3.n(j11), z3.n(j11)), Math.max(z3.i(j12), z3.i(j12)));
    }

    private static final int m(x5.p pVar, long j11, h3 h3Var) {
        float fH = h3Var != null ? h3Var.h() : 0.0f;
        int i11 = (int) (4294967295L & j11);
        int iT = pVar.t(Float.intBitsToFloat(i11));
        if (Float.intBitsToFloat(i11) >= pVar.y(iT) - fH && Float.intBitsToFloat(i11) <= pVar.o(iT) + fH) {
            int i12 = (int) (j11 >> 32);
            if (Float.intBitsToFloat(i12) >= (-fH) && Float.intBitsToFloat(i12) <= pVar.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + fH) {
                return iT;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(n3 n3Var, long j11, h3 h3Var) {
        TextLayoutResult value;
        x5.p multiParagraph;
        y5 y5VarN = n3Var.n();
        if (y5VarN == null || (value = y5VarN.getValue()) == null || (multiParagraph = value.getMultiParagraph()) == null) {
            return -1;
        }
        return o(multiParagraph, j11, n3Var.m(), h3Var);
    }

    private static final int o(x5.p pVar, long j11, InterfaceC2371a0 interfaceC2371a0, h3 h3Var) {
        long jH;
        int iM;
        if (interfaceC2371a0 == null || (iM = m(pVar, (jH = interfaceC2371a0.h(j11)), h3Var)) == -1) {
            return -1;
        }
        return pVar.A(u4.e.g(jH, 0.0f, (pVar.y(iM) + pVar.o(iM)) / 2.0f, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p(TextLayoutResult textLayoutResult, long j11, long j12, InterfaceC2371a0 interfaceC2371a0, h3 h3Var) {
        if (textLayoutResult == null || interfaceC2371a0 == null) {
            return z3.INSTANCE.a();
        }
        long jH = interfaceC2371a0.h(j11);
        long jH2 = interfaceC2371a0.h(j12);
        int iM = m(textLayoutResult.getMultiParagraph(), jH, h3Var);
        int iM2 = m(textLayoutResult.getMultiParagraph(), jH2, h3Var);
        if (iM != -1) {
            if (iM2 != -1) {
                iM = Math.min(iM, iM2);
            }
            iM2 = iM;
        } else if (iM2 == -1) {
            return z3.INSTANCE.a();
        }
        float fV = (textLayoutResult.v(iM2) + textLayoutResult.m(iM2)) / 2;
        int i11 = (int) (jH >> 32);
        int i12 = (int) (jH2 >> 32);
        return textLayoutResult.getMultiParagraph().G(new u4.g(Math.min(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12)), fV - 0.1f, Math.max(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12)), fV + 0.1f), l3.INSTANCE.a(), p3.INSTANCE.g());
    }

    private static final long q(x5.p pVar, u4.g gVar, InterfaceC2371a0 interfaceC2371a0, int i11, p3 p3Var) {
        return (pVar == null || interfaceC2371a0 == null) ? z3.INSTANCE.a() : pVar.G(gVar.r(interfaceC2371a0.h(u4.e.INSTANCE.c())), i11, p3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long r(n3 n3Var, u4.g gVar, int i11, p3 p3Var) {
        TextLayoutResult value;
        y5 y5VarN = n3Var.n();
        return q((y5VarN == null || (value = y5VarN.getValue()) == null) ? null : value.getMultiParagraph(), gVar, n3Var.m(), i11, p3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long s(n3 n3Var, u4.g gVar, u4.g gVar2, int i11, p3 p3Var) {
        long jR = r(n3Var, gVar, i11, p3Var);
        if (z3.h(jR)) {
            return z3.INSTANCE.a();
        }
        long jR2 = r(n3Var, gVar2, i11, p3Var);
        return z3.h(jR2) ? z3.INSTANCE.a() : l(jR, jR2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(TextLayoutResult textLayoutResult, int i11) {
        int iQ = textLayoutResult.q(i11);
        return (i11 == textLayoutResult.u(iQ) || i11 == TextLayoutResult.p(textLayoutResult, iQ, false, 2, null)) ? textLayoutResult.y(i11) != textLayoutResult.c(i11) : textLayoutResult.c(i11) != textLayoutResult.c(i11 - 1);
    }

    private static final boolean u(int i11) {
        int type = Character.getType(i11);
        return type == 14 || type == 13 || i11 == 10;
    }

    private static final boolean v(int i11) {
        int type = Character.getType(i11);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    private static final boolean w(int i11) {
        return Character.isWhitespace(i11) || i11 == 160;
    }

    private static final boolean x(int i11) {
        return w(i11) && !u(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long y(CharSequence charSequence, int i11) {
        int iCharCount = i11;
        while (iCharCount > 0) {
            int iC = g.c(charSequence, iCharCount);
            if (!w(iC)) {
                break;
            }
            iCharCount -= Character.charCount(iC);
        }
        while (i11 < charSequence.length()) {
            int iB = g.b(charSequence, i11);
            if (!w(iB)) {
                break;
            }
            i11 += g.a(iB);
        }
        return a4.b(iCharCount, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long z(PointF pointF) {
        float f11 = pointF.x;
        float f12 = pointF.y;
        return u4.e.e((((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L));
    }
}
