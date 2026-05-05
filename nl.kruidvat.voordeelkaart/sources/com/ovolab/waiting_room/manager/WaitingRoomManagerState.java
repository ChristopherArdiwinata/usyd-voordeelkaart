package com.ovolab.waiting_room.manager;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: WaitingRoomManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState;", "", "<init>", "()V", "c", "a", "e", "d", "b", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState$a;", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState$b;", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState$c;", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState$d;", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState$e;", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class WaitingRoomManagerState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: WaitingRoomManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState$a;", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState;", "<init>", "()V", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends WaitingRoomManagerState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f21567a = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.waiting_room.manager.WaitingRoomManagerState$b, reason: from toString */
    /* JADX INFO: compiled from: WaitingRoomManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState$b;", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState;", "", "message", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMessage", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Error extends WaitingRoomManagerState {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String message) {
            super(null);
            s.i(message, "message");
            this.message = message;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && s.e(this.message, ((Error) other).message);
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.message + ")";
        }
    }

    /* JADX INFO: compiled from: WaitingRoomManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState$c;", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState;", "<init>", "()V", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends WaitingRoomManagerState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f21569a = new c();

        private c() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WaitingRoomManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState$d;", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState;", "<init>", "()V", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends WaitingRoomManagerState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f21570a = new d();

        private d() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.waiting_room.manager.WaitingRoomManagerState$e, reason: from toString */
    /* JADX INFO: compiled from: WaitingRoomManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState$e;", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState;", "", "lobbyUrl", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Waiting extends WaitingRoomManagerState {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f21571c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String lobbyUrl;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String token;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Waiting(String lobbyUrl, String token) {
            super(null);
            s.i(lobbyUrl, "lobbyUrl");
            s.i(token, "token");
            this.lobbyUrl = lobbyUrl;
            this.token = token;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLobbyUrl() {
            return this.lobbyUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Waiting)) {
                return false;
            }
            Waiting waiting = (Waiting) other;
            return s.e(this.lobbyUrl, waiting.lobbyUrl) && s.e(this.token, waiting.token);
        }

        public int hashCode() {
            return (this.lobbyUrl.hashCode() * 31) + this.token.hashCode();
        }

        public String toString() {
            return "Waiting(lobbyUrl=" + this.lobbyUrl + ", token=" + this.token + ")";
        }
    }

    public /* synthetic */ WaitingRoomManagerState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private WaitingRoomManagerState() {
    }
}
