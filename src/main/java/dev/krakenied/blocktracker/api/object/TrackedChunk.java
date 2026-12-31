package dev.krakenied.blocktracker.api.object;

import dev.krakenied.blocktracker.api.data.PositionSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TrackedChunk {

    private final PositionSet positionSet;
    private boolean dirty;

    public TrackedChunk(final int @Nullable [] data) {
        this.positionSet = data != null ? new PositionSet(data) : new PositionSet();
    }

    public boolean isTracked(final int x, final int y, final int z) {
        return this.positionSet.contains(x, y, z);
    }

    public boolean track(final int x, final int y, final int z) {
        final boolean added = this.positionSet.add(x, y, z);
        this.dirty |= added;
        return added;
    }

    public boolean untrack(final int x, final int y, final int z) {
        final boolean removed = this.positionSet.remove(x, y, z);
        this.dirty |= removed;
        return removed;
    }

    public boolean isDirty() {
        return this.dirty;
    }

    public boolean isEmpty() {
        return this.positionSet.isEmpty();
    }

    public int @NotNull [] toIntArray() {
        return this.positionSet.toIntArray();
    }
}
