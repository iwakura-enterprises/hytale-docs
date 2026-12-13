package enterprises.iwakura.docs.object;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.foreign.MemorySegment;
import java.util.concurrent.CompletableFuture;

import org.jspecify.annotations.NonNull;

import com.hypixel.hytale.server.core.asset.common.CommonAsset;

import lombok.Getter;

@Getter
public class RuntimeCommonAsset extends CommonAsset {

    private final byte[] data;

    public RuntimeCommonAsset(String name, byte[] data) {
        super(name, data);
        this.data = data;
    }

    @Override
    protected CompletableFuture<byte[]> getBlob0() {
        return CompletableFuture.completedFuture(data);
    }

    @Override
    protected @NonNull MemorySegment readBlobPrefix(int length) throws IOException {
        try (var stream = new ByteArrayInputStream(data)) {
            return MemorySegment.ofArray(stream.readNBytes(length));
        }
    }
}