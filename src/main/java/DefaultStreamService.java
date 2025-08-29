public class DefaultStreamService implements StreamService {
        private Map<String, Object> fields;
        private List<Stream> streams;

        public DefaultStreamService() {
            streams = new List<>();
            fields = new Map<>();
        }

        public DefaultStreamService(List<Stream> streams) {
            this.streams = streams;
        }

        public Stream create(Map<String, Object> fields) {
            this.fields = fields;
            return null;
        }

        public String save(Stream stream) {
            streams.add(stream);
            return stream.getId();
        }

        public Stream load(String id) {
            for (Stream s : streams) {
                if (s.getId().equals(id))
                    return s;
            }
            return null;
        }

        public void destroy(Stream stream) {}

        public List<Stream> loadAll() {
            return streams;
        }

        public List<Stream> loadAllEnabled() {
            return streams;
        }

        /**
         * @return the total number of streams
         */
        public long count() {
            return streams.size();
        }

        public void pause(Stream stream) {}

        public void resume(Stream stream) {}

        public List<StreamRule> getStreamRules(Stream stream) {
            return null;
        }

        public List<Stream> loadAllWithConfiguredAlertConditions() {
            return null;
        }
}