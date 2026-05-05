package iz;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfButtonComponent;
import com.ovolab.aswgandalf.model.GandalfCountdownComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfMobile;
import java.util.Calendar;
import kotlin.Metadata;
import oz.GandalfUIImage;
import pz.GandalfUIComponentProperties;
import tz.GandalfUICountdown;
import tz.GandalfUICountdownPeriod;

/* JADX INFO: compiled from: CountdownMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfCountdownComponent;", "Lqz/k;", "b", "(Lcom/ovolab/aswgandalf/model/GandalfCountdownComponent;)Lqz/k;", "", "timingEnd", "Ltz/a;", "a", "(Ljava/lang/String;)Ltz/a;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {
    public static final GandalfUICountdown a(String timingEnd) {
        long jA;
        kotlin.jvm.internal.s.i(timingEnd, "timingEnd");
        try {
            try {
                jA = lz.b.a(timingEnd, "yyyy-MM-dd'T'HH:mm:ssXXX");
            } catch (Exception unused) {
                jA = lz.b.a(timingEnd, "yyyy-MM-dd'T'HH:mm:ssZ");
            }
            long timeInMillis = jA - Calendar.getInstance().getTimeInMillis();
            if (timeInMillis < 0) {
                return new GandalfUICountdown(new GandalfUICountdownPeriod(0, 0), new GandalfUICountdownPeriod(0, 0), new GandalfUICountdownPeriod(0, 0), new GandalfUICountdownPeriod(0, 0));
            }
            int i11 = (int) (timeInMillis / ((long) 1000));
            int i12 = i11 / 86400;
            int i13 = (i11 % 86400) / 3600;
            int i14 = (i11 % 3600) / 60;
            int i15 = i11 % 60;
            return new GandalfUICountdown(new GandalfUICountdownPeriod(i12 / 10, i12 % 10), new GandalfUICountdownPeriod(i13 / 10, i13 % 10), new GandalfUICountdownPeriod(i14 / 10, i14 % 10), new GandalfUICountdownPeriod(i15 / 10, i15 % 10));
        } catch (Exception e11) {
            System.out.println((Object) ("Error parsing countdown date: " + timingEnd + " - " + e11.getMessage()));
            e11.printStackTrace();
            return new GandalfUICountdown(new GandalfUICountdownPeriod(0, 0), new GandalfUICountdownPeriod(0, 0), new GandalfUICountdownPeriod(0, 0), new GandalfUICountdownPeriod(0, 0));
        }
    }

    public static final qz.k b(GandalfCountdownComponent gandalfCountdownComponent) {
        GandalfUICountdown gandalfUICountdown;
        GandalfUIImage gandalfUIImage;
        GandalfImage mobile;
        kotlin.jvm.internal.s.i(gandalfCountdownComponent, "<this>");
        GandalfUIComponentProperties gandalfUIComponentPropertiesA = k.a(gandalfCountdownComponent);
        GandalfImage backgroundImage = gandalfCountdownComponent.getBackgroundImage();
        GandalfUIImage gandalfUIImageA = backgroundImage != null ? jz.d.a(backgroundImage) : null;
        GandalfMobile responsiveMedia = gandalfCountdownComponent.getResponsiveMedia();
        GandalfUIImage gandalfUIImageA2 = (responsiveMedia == null || (mobile = responsiveMedia.getMobile()) == null) ? null : jz.d.a(mobile);
        String content = gandalfCountdownComponent.getContent();
        GandalfButtonComponent button = gandalfCountdownComponent.getButton();
        oz.c cVarA = button != null ? jz.c.a(button) : null;
        Boolean gandalfPushNotification = gandalfCountdownComponent.getGandalfPushNotification();
        String gandalfTextPushNotification = gandalfCountdownComponent.getGandalfTextPushNotification();
        String gandalfTitlePushNotification = gandalfCountdownComponent.getGandalfTitlePushNotification();
        String gandalfTimingEnd = gandalfCountdownComponent.getGandalfTimingEnd();
        String gandalfGroups = gandalfCountdownComponent.getGandalfGroups();
        String gandalfReschedule = gandalfCountdownComponent.getGandalfReschedule();
        String gandalfTimingEnd2 = gandalfCountdownComponent.getGandalfTimingEnd();
        if (gandalfTimingEnd2 == null || (gandalfUICountdown = a(gandalfTimingEnd2)) == null) {
            gandalfUIImage = gandalfUIImageA;
            gandalfUICountdown = new GandalfUICountdown(new GandalfUICountdownPeriod(0, 0), new GandalfUICountdownPeriod(0, 0), new GandalfUICountdownPeriod(0, 0), new GandalfUICountdownPeriod(0, 0));
        } else {
            gandalfUIImage = gandalfUIImageA;
        }
        return new qz.k(gandalfUIComponentPropertiesA, gandalfUIImage, gandalfUIImageA2, content, cVarA, gandalfPushNotification, gandalfTextPushNotification, gandalfTitlePushNotification, gandalfTimingEnd, gandalfGroups, gandalfReschedule, gandalfUICountdown, gandalfCountdownComponent.getHeaderColor());
    }
}
