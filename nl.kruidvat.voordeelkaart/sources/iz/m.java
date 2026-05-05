package iz;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: DigitalSavingsMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsComponent;", "Lqz/m;", "a", "(Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsComponent;)Lqz/m;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final qz.m a(com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent r11) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.s.i(r11, r0)
            com.ovolab.aswgandalf.model.GandalfDigitalSavings r0 = r11.getGandalfPageEntity()
            r1 = 0
            if (r0 == 0) goto L51
            java.lang.String r0 = r0.getEarningEndDate()
            if (r0 == 0) goto L51
            java.lang.String r2 = "yyyy-MM-dd'T'HH:mm:ssXXX"
            long r2 = lz.b.a(r0, r2)     // Catch: java.lang.Exception -> L19
            goto L1f
        L19:
            java.lang.String r2 = "yyyy-MM-dd'T'HH:mm:ssZ"
            long r2 = lz.b.a(r0, r2)     // Catch: java.lang.Exception -> L4e
        L1f:
            java.util.Calendar r0 = java.util.Calendar.getInstance()     // Catch: java.lang.Exception -> L4e
            long r4 = r0.getTimeInMillis()     // Catch: java.lang.Exception -> L4e
            long r2 = r2 - r4
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L4e
            r0 = 86400000(0x5265c00, float:7.82218E-36)
            long r4 = (long) r0     // Catch: java.lang.Exception -> L4e
            long r2 = r2 / r4
            int r0 = (int) r2     // Catch: java.lang.Exception -> L4e
            com.ovolab.aswgandalf.model.GandalfDigitalSavings r2 = r11.getGandalfPageEntity()     // Catch: java.lang.Exception -> L4e
            if (r2 == 0) goto L4e
            java.lang.String r3 = r2.getCountdown()     // Catch: java.lang.Exception -> L4e
            if (r3 == 0) goto L4e
            java.lang.String r4 = "{{leftdays}}"
            java.lang.String r5 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L4e
            r7 = 4
            r8 = 0
            r6 = 0
            java.lang.String r0 = x60.r.P(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L4e
            goto L4f
        L4e:
            r0 = r1
        L4f:
            r4 = r0
            goto L52
        L51:
            r4 = r1
        L52:
            qz.m r2 = new qz.m
            pz.b r3 = iz.k.a(r11)
            com.ovolab.aswgandalf.model.GandalfDigitalSavings r0 = r11.getGandalfPageEntity()
            if (r0 == 0) goto L64
            java.lang.String r0 = r0.getAccountId()
            r5 = r0
            goto L65
        L64:
            r5 = r1
        L65:
            com.ovolab.aswgandalf.model.GandalfDigitalSavings r0 = r11.getGandalfPageEntity()
            if (r0 == 0) goto L74
            java.lang.String r0 = r0.getTitle()
            if (r0 != 0) goto L72
            goto L74
        L72:
            r6 = r0
            goto L80
        L74:
            com.ovolab.aswgandalf.model.GandalfDigitalSavings r0 = r11.getGandalfPageEntity()
            if (r0 == 0) goto L7f
            java.lang.String r0 = r0.getAlternativeTitle()
            goto L72
        L7f:
            r6 = r1
        L80:
            com.ovolab.aswgandalf.model.GandalfDigitalSavings r0 = r11.getGandalfPageEntity()
            if (r0 == 0) goto L8c
            java.lang.String r0 = r0.getImage()
            r7 = r0
            goto L8d
        L8c:
            r7 = r1
        L8d:
            com.ovolab.aswgandalf.model.GandalfDigitalSavings r0 = r11.getGandalfPageEntity()
            if (r0 == 0) goto L99
            java.lang.String r0 = r0.getButton()
            r8 = r0
            goto L9a
        L99:
            r8 = r1
        L9a:
            com.ovolab.aswgandalf.model.GandalfDigitalSavings r0 = r11.getGandalfPageEntity()
            if (r0 == 0) goto La6
            java.lang.String r0 = r0.getBottomText()
            r9 = r0
            goto La7
        La6:
            r9 = r1
        La7:
            com.ovolab.aswgandalf.model.GandalfDigitalSavings r11 = r11.getGandalfPageEntity()
            if (r11 == 0) goto Lb1
            java.lang.Integer r1 = r11.getFullCard()
        Lb1:
            r10 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: iz.m.a(com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent):qz.m");
    }
}
