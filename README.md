# Stream Worker

A Scala 3 library for processing ordered inputs with recoverable state and
at-least-once output delivery.

A `Processor.step(config, state, event)` returns the next state and ordered
outputs. The caller supplies input positions, timestamps and any timer
events. `StreamWorker` saves the position, state and pending outputs in one
checkpoint, then confirms input delivery. After a restart it republishes
pending outputs using the same output IDs.

## Use the library

Add the Scala 3 JAR from the [release](https://github.com/yarkivaev/stream-worker/releases)
to your project. The release POM lists its Cats Effect, FS2, Circe and Doobie
dependencies. An sbt project with these dependencies can download the pinned
JAR directly.

```scala
libraryDependencies += ("io.yarkivaev" %% "stream-worker" % "0.1.0").from(
  "https://github.com/yarkivaev/stream-worker/releases/download/v0.1.0/stream-worker_3-0.1.0.jar"
)
```

Implement `Processor`, provide an ordered `fs2.Stream` of `Delivery` values,
and deduplicate confirmed outputs by `OutputId` at the receiving sink.
Each position identifies one immutable input record. Start a new run when
switching to an independent input. Use an explicit checkpoint migration to
resume the same run with new rules.

## Store checkpoints in PostgreSQL

Apply [the checkpoint migration](db/001__stream_worker_checkpoint.sql) and
construct `PgCheckpointStore` with a Doobie transactor and Circe codecs for
state and output. The coordinator supplies a strictly increasing ownership
token. Claiming a task preserves its progress and outbox. The sink must also
check ownership at the point where it applies an output.

Use JDK 21 and run `sbt test package`. Set `STREAM_WORKER_TEST_JDBC` to test
against a PostgreSQL database with the migration applied. The test accepts
`PGUSER` and `PGPASSWORD`.

## Releases

GitHub Actions builds and tests the library with PostgreSQL on each pull request
and on `main`. To release a new version, update `version` in `build.sbt`.
After the tests pass on `main`, the release job publishes the exact tested JAR,
its SHA-256, the POM and the database migration. Published versions are immutable.
