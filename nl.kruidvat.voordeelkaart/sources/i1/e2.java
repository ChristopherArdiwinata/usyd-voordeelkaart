package i1;

import java.util.List;

/* JADX INFO: compiled from: RequestProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public interface e2 {

    /* JADX INFO: compiled from: RequestProcessor.java */
    public interface b {
        androidx.camera.core.impl.k getParameters();

        List<Integer> getTargetOutputConfigIds();

        int getTemplateId();
    }

    void a();

    void b();

    int c(b bVar, a aVar);

    int d(b bVar, a aVar);

    int e(List<b> list, a aVar);

    /* JADX INFO: compiled from: RequestProcessor.java */
    public interface a {
        default void onCaptureSequenceAborted(int i11) {
        }

        default void onCaptureCompleted(b bVar, v vVar) {
        }

        default void onCaptureFailed(b bVar, n nVar) {
        }

        default void onCaptureProgressed(b bVar, v vVar) {
        }

        default void onCaptureSequenceCompleted(int i11, long j11) {
        }

        default void onCaptureBufferLost(b bVar, long j11, int i11) {
        }

        default void onCaptureStarted(b bVar, long j11, long j12) {
        }
    }
}
