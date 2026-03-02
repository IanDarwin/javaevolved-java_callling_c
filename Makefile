run:
	cd oldway; make run
	cd newway; make run

wc:
	wc -l oldway/*.{java,c,h}
	wc -l newway/*.{java,c}
