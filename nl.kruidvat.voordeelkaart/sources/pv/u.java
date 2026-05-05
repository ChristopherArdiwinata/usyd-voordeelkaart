package pv;

import com.google.firebase.Timestamp;
import com.google.protobuf.s1;
import cx.q;
import cx.x;

/* JADX INFO: compiled from: ServerTimestamps.java */
/* JADX INFO: loaded from: classes4.dex */
public final class u {
    public static s1 a(x xVar) {
        return xVar.w0().f0("__local_write_time__").z0();
    }

    public static x b(x xVar) {
        x xVarE0 = xVar.w0().e0("__previous_value__", null);
        return c(xVarE0) ? b(xVarE0) : xVarE0;
    }

    public static boolean c(x xVar) {
        x xVarE0 = xVar != null ? xVar.w0().e0("__type__", null) : null;
        return xVarE0 != null && "server_timestamp".equals(xVarE0.y0());
    }

    public static x d(Timestamp timestamp, x xVar) {
        x xVarBuild = x.I0().P("server_timestamp").build();
        q.b bVarD = cx.q.j0().D("__type__", xVarBuild).D("__local_write_time__", x.I0().Q(s1.f0().C(timestamp.getSeconds()).B(timestamp.getNanoseconds())).build());
        if (c(xVar)) {
            xVar = b(xVar);
        }
        if (xVar != null) {
            bVarD.D("__previous_value__", xVar);
        }
        return x.I0().L(bVarD).build();
    }
}
