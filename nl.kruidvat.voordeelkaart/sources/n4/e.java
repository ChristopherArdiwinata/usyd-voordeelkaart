package n4;

import androidx.compose.runtime.tooling.DiagnosticComposeException;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ComposeStackTrace.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\f\u001a\u00020\u000b*\u00060\tj\u0002`\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000e\u001a\u00020\u000b*\u00060\tj\u0002`\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\r\u001a\u0019\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u00020\u000b*\u00060\tj\u0002`\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"", "Lkotlin/Function0;", "Ln4/a;", "trace", "", "f", "(Ljava/lang/Throwable;Lz30/a;)Z", "d", "(Ljava/lang/Throwable;Lz30/a;)Ljava/lang/Throwable;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Ll30/j0;", "c", "(Ljava/lang/StringBuilder;Ln4/a;)V", "b", "", "Ln4/d;", "e", "(Ln4/a;)Ljava/util/List;", "a", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final void a(StringBuilder sb2, a aVar) {
        List<ComposeStackTraceFrame> listE = e(aVar);
        int size = listE.size();
        for (int i11 = 0; i11 < size; i11++) {
            ComposeStackTraceFrame composeStackTraceFrame = listE.get(i11);
            sb2.append("\tat $$compose.m$");
            sb2.append(composeStackTraceFrame.getGroupKey());
            sb2.append("(SourceFile:1)");
            sb2.append('\n');
            kotlin.jvm.internal.s.h(sb2, "append(...)");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[PHI: r9
      0x003a: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v14 java.lang.String) binds: [B:7:0x0027, B:12:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(java.lang.StringBuilder r12, n4.a r13) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n4.e.b(java.lang.StringBuilder, n4.a):void");
    }

    public static final void c(StringBuilder sb2, a aVar) {
        if (aVar.b()) {
            b(sb2, aVar);
        } else {
            a(sb2, aVar);
        }
    }

    public static final Throwable d(Throwable th2, z30.a<a> aVar) {
        f(th2, aVar);
        return th2;
    }

    public static final List<ComposeStackTraceFrame> e(a aVar) {
        int[] iArr = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_GEO_RULE_ENABLED, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED, R.styleable.AppCompatTheme_windowMinWidthMinor, -127, 126665345, 200};
        int size = aVar.a().size();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < size) {
            int i12 = i11 + 1;
            ComposeStackTraceFrame composeStackTraceFrame = aVar.a().get(i11);
            if (!kotlin.collections.n.b0(iArr, composeStackTraceFrame.getGroupKey())) {
                if (composeStackTraceFrame.getGroupKey() == 100) {
                    int i13 = i11 + 2;
                    if (i13 < size && aVar.a().get(i13).getGroupKey() == 1000) {
                        break;
                    }
                    kotlin.collections.u.O(arrayList);
                } else {
                    arrayList.add(composeStackTraceFrame);
                }
            }
            i11 = i12;
        }
        return arrayList;
    }

    public static final boolean f(Throwable th2, z30.a<a> aVar) {
        DiagnosticComposeException diagnosticComposeException;
        List<Throwable> listB = l30.g.b(th2);
        int size = listB.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            if (listB.get(i11) instanceof DiagnosticComposeException) {
                return false;
            }
        }
        try {
            a aVarInvoke = aVar.invoke();
            if (aVarInvoke != null && !aVarInvoke.a().isEmpty()) {
                z11 = true;
            }
            if (z11) {
                kotlin.jvm.internal.s.f(aVarInvoke);
                diagnosticComposeException = new DiagnosticComposeException(aVarInvoke);
            } else {
                diagnosticComposeException = null;
            }
        } catch (Throwable th3) {
            diagnosticComposeException = th3;
        }
        if (diagnosticComposeException != null) {
            l30.g.a(th2, diagnosticComposeException);
        }
        return z11;
    }
}
