SUBDIRS = oldway newway

run:
	for d in ${SUBDIRS}; do (cd $$d; make run;) done

wc:
	wc -l oldway/*.{java,c,h}
	wc -l newway/*.{java,c}

clean:
	for d in $(SUBDIRS); do (cd $$d; make clean;) done
