package k10;

import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.ovolab.waiting_room.networking.service.data.QueueStatusPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: QueueStatusPayload.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"", "Lcom/ovolab/waiting_room/networking/service/data/QueueStatusPayload;", "a", "(Ljava/lang/String;)Lcom/ovolab/waiting_room/networking/service/data/QueueStatusPayload;", "waiting-room_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final QueueStatusPayload a(String str) {
        s.i(str, "<this>");
        Object objFromJson = new Gson().fromJson(str, (Class<Object>) QueueStatusPayload.class);
        s.h(objFromJson, "fromJson(...)");
        return (QueueStatusPayload) objFromJson;
    }
}
