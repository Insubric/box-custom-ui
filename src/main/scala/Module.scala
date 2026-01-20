import ch.wsl.box.client.services.{ClientSession, DataAccessObject, HttpClient, Navigator, NotificationChannel, NotificationWebSocket, REST}
import ch.wsl.box.client.services.impl.{DaoPassthroughImpl, HttpClientImpl, RestImpl}
import ch.wsl.box.client.styles.{BoxStyleFactory, GlobalStyleFactory}
import wvlet.airframe.newDesign

object Module {
  val base = newDesign
    .bind[HttpClient].to[HttpClientImpl]
    .bind[REST].to[RestImpl]
    .bind[DataAccessObject].to[DaoPassthroughImpl]
    .bind[ClientSession].toEagerSingleton
    .bind[Navigator].toEagerSingleton
    .bind[NotificationChannel].to[NotificationWebSocket]
    .bind[BoxStyleFactory].to[GlobalStyleFactory]
}
